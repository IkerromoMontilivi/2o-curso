package interfaces;

import java.sql.SQLException;

import model.Order;

public interface DAOOrder {

    public Order GetOrder(int orderNumber);

    public boolean IsDeliverable(int orderNumber);

    public boolean ChangeStatus(int orderNumber, String newStatus) throws SQLException;
}