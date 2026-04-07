package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import implementations.DAOCustomerImpl;
import implementations.DAOOrderDetailImpl;
import implementations.DAOOrderImpl;
import implementations.DAOProductImpl;
import implementations.DAOProductLineImpl;

public class DAOHBFactory implements AutoCloseable {

    public enum InstanceType {
        PRODUCTLINE, PRODUCT, ORDER, CUSTOMER, ORDERDETAIL
    }

    private EntityManagerFactory enFactory = null;
    private EntityManager entityManager = null;
    private EntityTransaction tx = null;

    public DAOHBFactory(String unitatDePersistencia) {
        this.enFactory = Persistence.createEntityManagerFactory(unitatDePersistencia);
        this.entityManager = enFactory.createEntityManager();
        this.tx = entityManager.getTransaction();
    }

    public Object createDAOInstance(InstanceType tipus) {
        Object instanciaDAO = null;

        switch (tipus) {
            case PRODUCTLINE:
                instanciaDAO = new DAOProductLineImpl(entityManager, tx);
                break;
            case ORDER:
                instanciaDAO = new DAOOrderImpl(entityManager, tx);
                break;
            case ORDERDETAIL:
                instanciaDAO = new DAOOrderDetailImpl(entityManager, tx);
                break;
            case PRODUCT:
                instanciaDAO = new DAOProductImpl(entityManager, tx);
                break;
            case CUSTOMER:
                instanciaDAO = new DAOCustomerImpl(entityManager, tx);
                break;
        }

        return instanciaDAO;
    }

    @Override
    public void close() throws Exception {
        if (entityManager != null) {
            entityManager.close();
        }
        if (enFactory != null) {
            enFactory.close();
        }
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }

    public EntityTransaction getTx() {
        return tx;
    }
}