package interfaces;

import java.util.List;

import model.DetallePedido;

public interface DAODetallePedido {

    List<DetallePedido> getDetallesFromPedido(int codigoPedido);
}