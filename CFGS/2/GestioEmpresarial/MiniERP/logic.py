from models import Usuari, Producte, Client, LiniaComanda, Comanda
from dao import UsuariDAO, ProducteDAO, ClientDAO, ComandaDAO
from sqlalchemy.exc import NoResultFound
from config import Session


def validar_credencials(username, password):
    try:
        dao = UsuariDAO()
        usuari = dao.get_by_username(username)
        if usuari and usuari.check_password(password):
            return usuari
        return None
    except NoResultFound:
        return None
    except Exception as e:
        print(f"ERROR EN VALIDAR CREDENCIALS: {e}")
        return None

def obtenir_productes():
    try:
        dao = ProducteDAO()
        return dao.get_all()
    except Exception as e:
        print(f"ERROR EN OBTENIR PRODUCTES: {e}")
        return []

def obtenir_clients():
    try:
        dao = ClientDAO()
        return dao.get_all()
    except Exception as e:
        print(f"ERROR EN OBTENIR CLIENTS: {e}")
        return []

def obtenir_comandes():
    try:
        dao = ComandaDAO()
        return dao.get_all()
    except Exception as e:
        print(f"ERROR EN OBTENIR COMANDES: {e}")
        return []

def crear_comanda(client_id, usuari_creador, linies_data):
    try:
        dao_client = ClientDAO()
        client = dao_client.get_by_id(client_id)

        if not client:
            print("Client no trobat.")
            return None

        comanda = Comanda(client_id=client_id, creator_id=usuari_creador.id, total=0.0, estat='Pendent')
        total_comanda = 0.0
        linies_comanda = []
        
        for prod_id, quantitat in linies_data:
            dao_producte = ProducteDAO()
            producte = dao_producte.get_by_id(prod_id)
            
            if not producte or producte.stock < quantitat:
                print(f"Error: Producte {prod_id} no vàlid o estoc insuficient.")
                return None

            subtotal_linia = quantitat * producte.preu
            
            linia = LiniaComanda(
                producte_id=prod_id,
                quantitat=quantitat,
                preu_unitari=producte.preu,
                subtotal=subtotal_linia
            )
            linies_comanda.append(linia)
            total_comanda += subtotal_linia
        
        if not linies_comanda:
            print("La comanda no conté línies de producte.")
            return None

        comanda.total = total_comanda
        comanda.linies = linies_comanda

        dao_comanda = ComandaDAO()
        return dao_comanda.afegir(comanda)

    except Exception as e:
        print(f"ERROR al crear la comanda: {e}")
        return None
    
def ajustar_stock_producte(producte_id: int, nou_stock: int):
    try:
        dao = ProducteDAO()
        
        producte = dao.get_by_id(producte_id)

        if not producte:
            print(f"Producte amb ID {producte_id} no trobat.")
            return None

        if nou_stock < 0:
            print("L'estoc no pot ser negatiu.")
            return None

        producte.stock = nou_stock
        
        return dao.modificar(producte)

    except Exception as e:
        print(f"ERROR al ajustar l'estoc del producte {producte_id}: {e}")
        return None
    

    
def canviar_estat_comanda(comanda_id, nou_estat):
    try:
        from models import Comanda

        with Session() as session:

            comanda = session.query(Comanda).get(comanda_id) 
            
            if not comanda:
                print(f"ADVERTENCIA: Comanda amb ID {comanda_id} no trobada.")
                return False

            comanda.estat = nou_estat.capitalize()
            session.commit()
            return True
            
    except Exception as e:
        print(f"ERROR al canviar l'estat de la comanda {comanda_id}: {e}")
        return False


def eliminar_comanda(comanda_id):
    try:
        dao = ComandaDAO()
        return dao.eliminar(Comanda, comanda_id)
    except:
        return False
    
def crear_producte(nom, sku, preu, stock):
    try:
        from models import Producte
        dao = ProducteDAO()

        producte = Producte(
            nom=nom,
            sku=sku,
            preu=preu,
            stock=stock
        )

        return dao.afegir(producte)

    except Exception as e:
        print(f"ERROR al crear producte: {e}")
        return None
    
def eliminar_producte(prod_id):
    try:
        dao = ProducteDAO()
        return dao.eliminar(Producte, prod_id)
    except Exception as e:
        print(f"ERROR al eliminar producte: {e}")
        return False
