from config import Session
from models import Usuari, Producte, Client, Proveidor, Comanda
from sqlalchemy.exc import SQLAlchemyError
from sqlalchemy.orm import joinedload
from sqlalchemy import inspect

class BaseDAO:

    def get_all(self, model):
        with Session() as session:
            return session.query(model).all()

    def get_by_id(self, model, pk_id: int):
        with Session() as session:
            return session.query(model).get(pk_id)

    def afegir(self, obj):
        with Session() as session:
            try:
                session.add(obj)
                session.commit()
                # Refresca l'objecte per obtenir l'ID si s'ha generat
                session.refresh(obj) 
                return obj
            except SQLAlchemyError as e:
                session.rollback()
                print(f"ERROR al afegir: {e}")
                return None

    def modificar(self, obj):
        with Session() as session:
            try:
                # Merge s'utilitza per adjuntar un objecte potencialment deslligat a la sessió
                obj_merged = session.merge(obj) 
                session.commit()
                # Refresca l'objecte per assegurar-nos que tenim els valors actualitzats
                session.refresh(obj_merged) 
                return obj_merged
            except SQLAlchemyError as e:
                session.rollback()
                print(f"ERROR al modificar: {e}")
                return None

    def eliminar(self, model, pk_id: int):
        with Session() as session:
            try:
                obj = session.query(model).get(pk_id)
                if obj:
                    session.delete(obj)
                    session.commit()
                    return True
                return False
            except SQLAlchemyError as e:
                session.rollback()
                print(f"ERROR al eliminar: {e}")
                return False

class UsuariDAO(BaseDAO):

    def get_by_username(self, username: str):
        with Session() as session:
            return session.query(Usuari).filter(Usuari.username == username).first()

class ProducteDAO(BaseDAO):

    def get_all(self):
        return super().get_all(Producte)
    
    def get_by_id(self, pk_id: int):
        # Model no es necessari, però mantinc la signatura del BaseDAO
        return super().get_by_id(Producte, pk_id)

    def modificar(self, obj):
        return super().modificar(obj)


class ClientDAO(BaseDAO):

    def get_all(self):
        return super().get_all(Client)
    
    def get_by_id(self, pk_id: int):
        return super().get_by_id(Client, pk_id)
    
class ProveidorDAO(BaseDAO):

    def get_all(self):
        return super().get_all(Proveidor)

class ComandaDAO(BaseDAO):

    def get_all(self):
        with Session() as session:
            # Optimitza la càrrega amb joinedload per obtenir client i creador en una sola consulta
            comandes = session.query(Comanda).options(joinedload(Comanda.client), joinedload(Comanda.creator)).all()
            return comandes

    def afegir(self, comanda):
        with Session() as session:
            try:
                # Adjunta la comanda a la sessió
                session.add(comanda)
                session.commit()
                session.refresh(comanda)

                # Descompte d'estoc per a cada línia de comanda
                for linia in comanda.linies:
                    # Carrega el producte des de la sessió
                    producte = session.query(Producte).get(linia.producte_id)
                    if producte:
                        producte.stock -= linia.quantitat
                        
                # Commit final per guardar la comanda i els canvis d'estoc
                session.commit()
                session.refresh(comanda)
                return comanda

            except SQLAlchemyError as e:
                session.rollback()
                print(f"ERROR al afegir comanda: {e}")
                return None

