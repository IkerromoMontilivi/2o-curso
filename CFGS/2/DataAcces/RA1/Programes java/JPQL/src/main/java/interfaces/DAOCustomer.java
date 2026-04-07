package interfaces;

import java.sql.SQLException;

import model.Customer;
import model.CustomerAddress;

public interface DAOCustomer {

    public Customer GetCustomer(int customerNumber) throws SQLException;

    public boolean InsertCustomer(Customer unCustomer, CustomerAddress unaAdresa) throws SQLException;

    public boolean UpdateCustomerContact(int customerNumber, String lastName, String firstName) throws SQLException;

    public boolean UpdateCustomerAddress(int customerNumber, CustomerAddress adr) throws SQLException;

    public boolean DeleteCustomerAddress(int customerNumber) throws SQLException;

    public boolean DeleteCustomer(int customerNumber) throws SQLException;
}