package interfaces;

import model.Cliente;

public interface DAOPedido {

    Cliente getClienteFromPedido(int codigoPedido);
}