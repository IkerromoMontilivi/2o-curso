package interfaces;

import java.sql.SQLException;
import java.util.List;

import model.OrderDetail;

public interface DAOOrderDetail {

    public OrderDetail GetOrderDetail(int orderNumber, String productCode) throws SQLException;

    public List<OrderDetail> GetDetailsFromOrder(int orderNumber) throws SQLException;

    public boolean InsertOrderDetail(OrderDetail od) throws SQLException;

    public boolean DeleteOrderDetail(int orderNumber, String productCode) throws SQLException;

    public boolean UpdatePriceFromOrderDetail(int orderNumber, String productCode, double newPrice) throws SQLException;
}