from config import engine, Base, Session
from models import Usuari, Producte, Client, Proveidor, Comanda, LiniaComanda
from sqlalchemy.exc import SQLAlchemyError
import os
import random

def load_data_demo_usuaris():
    with Session() as session:
        try:
            session.query(Usuari).delete()
            session.query(Client).delete()
            session.query(Proveidor).delete()
            session.query(Producte).delete()
            session.query(Comanda).delete()
            
            admin = Usuari(username='admin', rol='admin')
            admin.set_password('admin123')
            
            user = Usuari(username='user', rol='empleat')
            user.set_password('user123')
            
            session.add_all([admin, user])
            session.commit()
            
            session.expunge_all()
            
            admin = session.query(Usuari).filter_by(username='admin').one()
            user = session.query(Usuari).filter_by(username='user').one()
            
            return admin, user
        except SQLAlchemyError as e:
            session.rollback()
            raise Exception(f"Error al carregar usuaris: {e}")

def load_data_demo_entitats():
    with Session() as session:
        try:
            client1 = Client(nom='Client A', contacte='c1@mail.com')
            client2 = Client(nom='Client B', contacte='c2@mail.com')
            
            proveidor1 = Proveidor(nom='Proveïdor X', contacte='p1@mail.com')
            proveidor2 = Proveidor(nom='Proveïdor Y', contacte='p2@mail.com')
            
            session.add_all([client1, client2, proveidor1, proveidor2])
            session.commit()
            
            session.expunge_all()
            
            client1 = session.query(Client).filter_by(nom='Client A').one()
            client2 = session.query(Client).filter_by(nom='Client B').one()
            proveidor1 = session.query(Proveidor).filter_by(nom='Proveïdor X').one()
            proveidor2 = session.query(Proveidor).filter_by(nom='Proveïdor Y').one()
            
            return client1, client2, proveidor1, proveidor2
        except SQLAlchemyError as e:
            session.rollback()
            raise Exception(f"Error al carregar entitats: {e}")

def load_data_demo_productes():
    productes_data = [
        {'sku': 'P001', 'nom': 'Portàtil', 'preu': 850.00, 'stock': 10},
        {'sku': 'P002', 'nom': 'Ratolí', 'preu': 15.50, 'stock': 50},
        {'sku': 'P003', 'nom': 'Monitor', 'preu': 250.00, 'stock': 20}
    ]
    
    productes = []
    with Session() as session:
        try:
            for data in productes_data:
                producte = Producte(sku=data['sku'], nom=data['nom'], preu=data['preu'], stock=data['stock'])
                session.add(producte)
                productes.append(producte) 
            session.commit()
            
            session.expunge_all()
            producte1 = session.query(Producte).filter_by(sku='P001').one()
            producte2 = session.query(Producte).filter_by(sku='P002').one()
            producte3 = session.query(Producte).filter_by(sku='P003').one()
            
            return producte1, producte2, producte3
        except SQLAlchemyError as e:
            session.rollback()
            raise Exception(f"Error al carregar productes: {e}")

def load_data_demo_comandes(admin, client1, productes):
    producte1, producte2, producte3 = productes[0], productes[1], productes[2]
    
    with Session() as session:
        try:
            producte1_attached = session.merge(producte1)
            producte2_attached = session.merge(producte2)

            comanda1 = Comanda(client_id=client1.id, creator_id=admin.id, total=958.50, estat='Finalitzada')
            
            linia1 = LiniaComanda(
                comanda=comanda1, 
                producte=producte1_attached, 
                quantitat=1, 
                preu_unitari=producte1_attached.preu, 
                subtotal=850.00
            )
            linia2 = LiniaComanda(
                comanda=comanda1, 
                producte=producte2_attached, 
                quantitat=7, 
                preu_unitari=producte2_attached.preu, 
                subtotal=108.50
            )
            
            comanda1.linies.extend([linia1, linia2])
            session.add(comanda1)
            session.commit()
        except SQLAlchemyError as e:
            session.rollback()
            raise Exception(f"Error al carregar comandes: {e}")

def load_data_demo():
    print("Carregant dades de demostració...")
    admin, user = load_data_demo_usuaris()
    client1, client2, proveidor1, proveidor2 = load_data_demo_entitats()
    producte1, producte2, producte3 = load_data_demo_productes() 
    
    load_data_demo_comandes(admin, client1, [producte1, producte2, producte3])    
    print("Dades de demostració carregades correctament.")

if __name__ == '__main__':
    if os.path.exists('minierp.db'):
        os.remove('minierp.db')
        
    Base.metadata.create_all(engine) 
    print("S'HA CREAT LA BASE DE DADES I LES TAULES.")

    load_data_demo()