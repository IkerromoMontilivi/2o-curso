package IMPLEMENTATIONS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

import INTERFACES.DAOComanda;
import model.Comanda;
import model.OrderDetail;

public class DAOComandaImpl implements DAOComanda {

    private Connection c;
    private PreparedStatement pGetCustomerNumber;
    private PreparedStatement pGetCustomerName;
    private PreparedStatement pGetOrderDetails;
    private PreparedStatement pUpdateOrderDetails;


    private DAOProductImpl daoProduct;
    public DAOComandaImpl(Connection c) throws SQLException {
        this.c = c;
        pGetCustomerNumber = c.prepareStatement(
            "SELECT customerNumber FROM orders WHERE orderNumber = ?"
        );

        pGetCustomerName = c.prepareStatement(
            "SELECT customerName FROM customers WHERE customerNumber = ?"
        );

        pGetOrderDetails = c.prepareStatement(
            "SELECT od.productCode, p.productDescription, od.quantityOrdered, od.priceEach " +
            "FROM orderdetails od " +
            "JOIN products p ON od.productCode = p.productCode " +
            "WHERE od.orderNumber = ?"
        );
       
        pUpdateOrderDetails = c.prepareStatement(
        	    "UPDATE orderdetails SET quantityOrdered = quantityOrdered + ?, priceEach = ? " + 
        	    "WHERE orderNumber = ? AND productCode = ? AND (quantityOrdered + ?) >= 0"
        	);
        daoProduct = new DAOProductImpl(this.c); 
    }

    @Override
    public void close() throws Exception {
        if (pGetCustomerNumber != null) pGetCustomerNumber.close();
        if (pGetCustomerName != null) pGetCustomerName.close();
        if (pGetOrderDetails != null) pGetOrderDetails.close();
        if (pUpdateOrderDetails != null) pUpdateOrderDetails.close();
        if (daoProduct != null) daoProduct.close();
    }

    @Override
    public Comanda GetComanda(int orderNumber) throws SQLException {
        pGetCustomerNumber.setInt(1, orderNumber);
        ResultSet rs = pGetCustomerNumber.executeQuery();

        if (!rs.next()) return null;

        int customerNumber = rs.getInt("customerNumber");

        String customerName = "";
        pGetCustomerName.setInt(1, customerNumber);
        rs = pGetCustomerName.executeQuery();

        if (rs.next()) {
            customerName = rs.getString("customerName");
        }
        rs.close();

        List<OrderDetail> detailList = new ArrayList<>();
        double grandTotal = 0;

        pGetOrderDetails.setInt(1, orderNumber);
        rs = pGetOrderDetails.executeQuery();

        while (rs.next()) {
            String productCode = rs.getString("productCode");
            String productDescription = rs.getString("productDescription");
            int qty = rs.getInt("quantityOrdered");
            double price = rs.getDouble("priceEach");

            detailList.add(new OrderDetail(productCode, productDescription, qty, price));

            grandTotal += qty * price;
        }

        rs.close();
        return new Comanda(
            orderNumber,
            customerNumber,
            customerName,
            detailList,
            grandTotal
        );
    }

    @Override
    public boolean UpdateOrderDetails(int orderNumber, List<OrderDetail> articles, double granTotal)
            throws SQLException {
        try {
            this.c.setAutoCommit(false);
            
            for (OrderDetail detail : articles) {
                String productCode = detail.getProductCode();
                double quantityChange = detail.getQuantityOrdered();


                pUpdateOrderDetails.setDouble(1, quantityChange); 
                pUpdateOrderDetails.setDouble(2, detail.getPriceEach());
                pUpdateOrderDetails.setInt(3, orderNumber);
                pUpdateOrderDetails.setString(4, productCode);
                pUpdateOrderDetails.setDouble(5, quantityChange);
                
                int orderRowsAffected = pUpdateOrderDetails.executeUpdate();

                if (orderRowsAffected == 0) {
                    if (quantityChange < 0) {
                         throw new SQLException("Error de comanda: No es pot reduir l'article " + productCode + " perque el total seria negatiu");
                    } else {
                        throw new SQLException("Error: L'OrderDetail amb codi " + productCode + " no existeix a la comanda " + orderNumber);
                    }
                }
                
                int stockRowsAffected = daoProduct.UpdateStock(productCode, quantityChange);
                
                if (stockRowsAffected == 0) {
                    if (quantityChange > 0) {
                         throw new SQLException("Error: Estoc global insuficient per al producte " + productCode + ". No es poden restar " + quantityChange + " unitats.");
                    } else {
                         throw new SQLException("Error: El producte " + productCode + " no existeix");
                    }
                }

            }
            this.c.commit();
            return true;
          
        }
        catch (SQLException e) {
            this.c.rollback();
            throw e; 
        }
        finally {
            this.c.setAutoCommit(true);
        }
    }
}