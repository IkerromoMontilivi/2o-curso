package implementations;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAOOficina;
import model.Oficina;

public class DAOOficinaImpl implements DAOOficina {

    private EntityManager em;
    private EntityTransaction tx;

    public DAOOficinaImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public void addOficina(Oficina oficina) {
        try {
            tx.begin();
            em.persist(oficina);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public Oficina getOficina(String codigoOficina) {
        return em.find(Oficina.class, codigoOficina);
    }

    @Override
    public void updateTelefonoOficina(String codigoOficina, String nuevoTelefono) {
        try {
            tx.begin();
            Oficina oficina = em.find(Oficina.class, codigoOficina);
            if (oficina != null) {
                oficina.setTelefono(nuevoTelefono);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }
    
    @Override
    public void deleteOficina(String codigoOficina) {
        try {
            tx.begin();

            em.createQuery("DELETE FROM Empleado e WHERE e.oficina.codigoOficina = :codigo")
              .setParameter("codigo", codigoOficina)
              .executeUpdate();

            Oficina oficina = em.find(Oficina.class, codigoOficina);
            if (oficina != null) {
                em.remove(oficina);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }
}