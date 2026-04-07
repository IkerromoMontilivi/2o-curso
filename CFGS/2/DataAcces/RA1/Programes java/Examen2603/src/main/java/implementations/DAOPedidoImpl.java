package implementations;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAOPedido;
import model.Cliente;
import model.Pedido;

public class DAOPedidoImpl implements DAOPedido {

    private EntityManager em;
    private EntityTransaction tx;

    public DAOPedidoImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public Cliente getClienteFromPedido(int codigoPedido) {
    	Cliente cliente = null;
        Pedido pedido = em.find(Pedido.class, codigoPedido);

        if (pedido != null) {
            cliente = pedido.getCliente();
        }

        return cliente;
    }
}