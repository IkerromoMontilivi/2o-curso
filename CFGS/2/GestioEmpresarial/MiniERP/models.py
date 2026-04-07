from sqlalchemy import Column, Integer, String, Float, DateTime, ForeignKey
from sqlalchemy.orm import relationship
from config import Base 
from datetime import datetime
import hashlib

class Usuari(Base):
    __tablename__ = 'usuari'
    id = Column(Integer, primary_key=True)
    username = Column(String, unique=True, nullable=False)
    password_hash = Column(String, nullable=False)
    rol = Column(String)

    def set_password(self, password):
        self.password_hash = hashlib.sha256(password.encode()).hexdigest()
        
    def check_password(self, password):
        return self.password_hash == hashlib.sha256(password.encode()).hexdigest()

class Producte(Base):
    __tablename__ = 'producte'
    id = Column(Integer, primary_key=True)
    sku = Column(String, unique=True, nullable=False)
    nom = Column(String, nullable=False)
    stock = Column(Integer, default=0)
    preu = Column(Float, nullable=False)
    
class Client(Base):
    __tablename__ = 'client'
    id = Column(Integer, primary_key=True)
    nom = Column(String, nullable=False)
    contacte = Column(String)

class Proveidor(Base):
    __tablename__ = 'proveidor'
    id = Column(Integer, primary_key=True)
    nom = Column(String, nullable=False)
    contacte = Column(String)
    
class Comanda(Base):
    __tablename__ = 'comanda'
    id = Column(Integer, primary_key=True)
    data = Column(DateTime, default=datetime.now)
    total = Column(Float, default=0.0)
    estat = Column(String, default='Pendent')

    client_id = Column(Integer, ForeignKey('client.id'))
    client = relationship("Client")

    creator_id = Column(Integer, ForeignKey('usuari.id'))
    creator = relationship("Usuari")
    
    linies = relationship("LiniaComanda", back_populates="comanda", cascade="all, delete-orphan")

class LiniaComanda(Base):
    __tablename__ = 'linia_comanda'
    id = Column(Integer, primary_key=True)
    
    comanda_id = Column(Integer, ForeignKey('comanda.id'))
    comanda = relationship("Comanda", back_populates="linies")
    
    producte_id = Column(Integer, ForeignKey('producte.id'))
    producte = relationship("Producte")
    
    quantitat = Column(Integer, nullable=False)
    preu_unitari = Column(Float, nullable=False)
    subtotal = Column(Float, nullable=False)