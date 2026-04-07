from sqlalchemy import create_engine
from sqlalchemy.orm import declarative_base, sessionmaker 

DATABASE = 'SQLite'

DB_FILE = 'minierp.db'
DATABASE_URL = f"sqlite:///{DB_FILE}" 

engine = create_engine(DATABASE_URL)

Session = sessionmaker(bind=engine)

Base = declarative_base()