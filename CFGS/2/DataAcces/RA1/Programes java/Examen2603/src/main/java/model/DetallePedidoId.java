package model;

import java.io.Serializable;
import java.util.Objects;

//Classe auxiliar
public class DetallePedidoId implements Serializable {

    private int codigoPedido;
    private String codigoProducto;

    public DetallePedidoId() {
    }

    public DetallePedidoId(int codigoPedido, String codigoProducto) {
        this.codigoPedido = codigoPedido;
        this.codigoProducto = codigoProducto;
    }

    public int getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(int codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetallePedidoId)) return false;
        DetallePedidoId that = (DetallePedidoId) o;
        return codigoPedido == that.codigoPedido &&
               Objects.equals(codigoProducto, that.codigoProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoPedido, codigoProducto);
    }
}