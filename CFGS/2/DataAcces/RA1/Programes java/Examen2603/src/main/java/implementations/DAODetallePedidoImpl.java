package implementations;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAODetallePedido;
import model.DetallePedido;

public class DAODetallePedidoImpl implements DAODetallePedido {

    private EntityManager em;
    private EntityTransaction tx;

    public DAODetallePedidoImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public List<DetallePedido> getDetallesFromPedido(int codigoPedido) {
        return em.createQuery(
                "SELECT d FROM DetallePedido d WHERE d.codigoPedido = :codigoPedido",
                DetallePedido.class)
                .setParameter("codigoPedido", codigoPedido)
                .getResultList();
    }
}