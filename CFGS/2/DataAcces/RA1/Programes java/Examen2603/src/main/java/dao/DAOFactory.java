package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import implementations.DAOOficinaImpl;
import implementations.DAOEmpleadoImpl;
import implementations.DAOPedidoImpl;
import implementations.DAODetallePedidoImpl;

public class DAOFactory implements AutoCloseable {

    public enum InstanceType {
        OFICINA, EMPLEADO, PEDIDO, DETALLEPEDIDO
    }

    private EntityManagerFactory enFactory = null;
    private EntityManager entityManager = null;
    private EntityTransaction tx = null;

    public DAOFactory(String unitatDePersistencia) {
        this.enFactory = Persistence.createEntityManagerFactory(unitatDePersistencia);
        this.entityManager = enFactory.createEntityManager();
        this.tx = entityManager.getTransaction();
    }

    public Object createDAOInstance(InstanceType tipus) {
        Object instanciaDAO = null;

        switch (tipus) {
            case OFICINA:
                instanciaDAO = new DAOOficinaImpl(entityManager, tx);
                break;
               
            case EMPLEADO:
                instanciaDAO = new DAOEmpleadoImpl(entityManager, tx);
                break;
                
            case PEDIDO:
                instanciaDAO = new DAOPedidoImpl(entityManager, tx);
                break;

            case DETALLEPEDIDO:
                instanciaDAO = new DAODetallePedidoImpl(entityManager, tx);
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