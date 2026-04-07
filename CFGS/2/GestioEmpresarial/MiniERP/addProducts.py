from config import engine, Base, Session
from models import Producte
from faker import Faker
from sqlalchemy.exc import SQLAlchemyError
import random

def omplir_productes_faker(num_productes=15):
    
    fake = Faker('es_ES')
    
    productes_a_afegir = []
    
    for i in range(1, num_productes + 1):
        producte = Producte(
            sku=f"PROD-{i:04d}",
            nom=f"{fake.word().capitalize()} {fake.word().capitalize()} - {random.choice(['XL', 'SM', 'GR'])}-{random.randint(10, 99)}",
            descripcio=fake.sentence(nb_words=10).replace('.', ''),
            preu=round(random.uniform(5.0, 500.0), 2),
            stock=random.randint(0, 200)
        )
        productes_a_afegir.append(producte)

    with Session() as session:
        try:
            # Esborrar productes existents per evitar duplicats i mantenir la taula neta
            session.query(Producte).delete()
            session.commit()
            
            # Afegir els nous productes
            session.add_all(productes_a_afegir)
            session.commit()
            
            print(f"S'han afegit {num_productes} productes de demostració a la taula 'producte'.")
            
        except SQLAlchemyError as e:
            session.rollback()
            print(f"Error en carregar les dades a la base de dades: {e}")

if __name__ == '__main__':
    Base.metadata.create_all(engine)
    
    op = input("VOLS OMPLIR LA TAULA 'producte' AMB 15 REGISTRES DE FAKER? (s/n): ")
    if op.lower() == 's':
        omplir_productes_faker(15)
    else:
        print("Operació cancel·lada.")