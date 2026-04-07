package implementations;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAOEmpleado;
import model.Empleado;
import model.Oficina;

public class DAOEmpleadoImpl implements DAOEmpleado {

    private EntityManager em;
    private EntityTransaction tx;

    public DAOEmpleadoImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public Empleado getEmpleado(int codigoEmpleado) {
        return em.find(Empleado.class, codigoEmpleado);
    }

    @Override
    public Oficina getOficinaEmpleado(int codigoEmpleado) {
    	Oficina oficina = null;
        Empleado empleado = em.find(Empleado.class, codigoEmpleado);
        if (empleado != null) {
        	oficina = empleado.getOficina();
        }
        return oficina;
    }
}