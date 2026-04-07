package IMPLEMENTATIONS;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import INTERFACES.DAOProduct;
import model.Product;

/**
 * Implementació de la interfície DAOProduct
 * per a la gestió de productes a la base de dades.
 */
public class DAOProductImpl implements DAOProduct {

    private Connection c;
    private PreparedStatement pGetProduct;
    private PreparedStatement pUpdateBuyPrice;
    private PreparedStatement pGetProductsByProductLine;
    private PreparedStatement pUpdateProductStock;
    /**
     * Sentència preparada per a la crida al procediment emmagatzemat d'inserció de productes.
     */
    private CallableStatement cSInsertProduct;

    /**
     * Constructor que inicialitza la connexió i prepara totes les sentències SQL,
     * incloent la crida al procediment emmagatzemat InsertProduct.
     *
     * @param c La connexió a la base de dades.
     * @throws SQLException Si ocurreix un error durant la preparació de les sentències.
     */
    public DAOProductImpl(Connection c) throws SQLException {
        this.c = c;
        pGetProduct = c.prepareStatement("SELECT * FROM products WHERE productCode = ?");
        pUpdateBuyPrice = c.prepareStatement("UPDATE products SET buyPrice = ? WHERE productCode = ?");
        pGetProductsByProductLine = c.prepareStatement("SELECT * FROM products WHERE productLine = ?");
        pUpdateProductStock = c.prepareStatement(
            "UPDATE products SET quantityInStock = quantityInStock - ? " + 
            "WHERE productCode = ? AND (quantityInStock - ?) >= 0" 
        );
        
        String sCallInsertProduct = "{CALL InsertProduct(?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        cSInsertProduct = c.prepareCall(sCallInsertProduct);
    }

    /**
     * Executa la crida al procediment emmagatzemat per a inserir un objecte Product.
     *
     * @param p L'objecte Product amb les dades a inserir.
     * @throws SQLException Si ocurreix un error en l'execució del procediment.
     */
    public void InsertProduct(Product p) throws SQLException {
        cSInsertProduct.setString(1, p.getProductCode());
        cSInsertProduct.setString(2, p.getProductName());
        cSInsertProduct.setString(3, p.getProductLine());
        cSInsertProduct.setString(4, p.getProductScale());
        cSInsertProduct.setString(5, p.getProductVendor());
        cSInsertProduct.setString(6, p.getProductDescription());
        cSInsertProduct.setInt(7, p.getQuantityStock());
        cSInsertProduct.setDouble(8, p.getBuyPrice());
        cSInsertProduct.setDouble(9, p.getMSRP());
        cSInsertProduct.executeUpdate();
    }

    /**
     * Insereix una llista de productes utilitzant una transacció.
     * Si qualsevol inserció falla, es realitza un rollback de tota la llista.
     *
     * @param products Llista de productes a inserir.
     * @return true si la transacció s'ha completat correctament.
     * @throws SQLException Si ocorre un error durant la transacció.
     */
    @Override
    public boolean InsertProducts(List<Product> products) throws SQLException {
        boolean fet = false;
        try {
            c.setAutoCommit(false);
            for (Product p : products) {
                InsertProduct(p);
            }
            c.commit();
            fet = true;
        } catch (SQLException e) {
            c.rollback();
            System.out.println("Transaction rolled back due to an exception: " + e.getMessage());
            throw e;
        } finally {
            c.setAutoCommit(true);
        }
        return fet;
    }

    @Override
    public Product GetProduct(String codiProducte) throws SQLException {
        pGetProduct.setString(1, codiProducte);
        ResultSet rs = pGetProduct.executeQuery();

        if (rs.next()) {
            return rsToProductModel(rs);
        }
        return null;
    }
    
    @Override
    public int UpdateBuyPrice(String productCode, double percentatge) throws SQLException {
        Product p = GetProduct(productCode);
        if (p == null) return 0;

        double nouPreu = p.getBuyPrice() * (1 + percentatge / 100.0);

        pUpdateBuyPrice.setDouble(1, nouPreu);
        pUpdateBuyPrice.setString(2, productCode);

        return pUpdateBuyPrice.executeUpdate();
    }

    @Override
    public List<Product> GetProductsByProductLine(String productLine) throws SQLException {
        List<Product> resultat = new ArrayList<>();

        pGetProductsByProductLine.setString(1, productLine);
        ResultSet rs = pGetProductsByProductLine.executeQuery();

        while (rs.next()) {
            resultat.add(rsToProductModel(rs));
        }

        return resultat;
    }
    
    public int UpdateStock(String productCode, double quantityChange) throws SQLException {
        pUpdateProductStock.setDouble(1, quantityChange);
        pUpdateProductStock.setString(2, productCode);
        pUpdateProductStock.setDouble(3, quantityChange);
        return pUpdateProductStock.executeUpdate();
    }

    /**
     * Transforma un registre del ResultSet en un objecte Product.
     */
    private Product rsToProductModel(ResultSet rs) throws SQLException {
        return new Product(
            rs.getString("productCode"),
            rs.getString("productName"),
            rs.getString("productDescription"),
            rs.getString("productLine"),
            rs.getString("productScale"),
            rs.getString("productVendor"),
            rs.getInt("quantityInStock"),
            rs.getDouble("buyPrice"),
            rs.getDouble("MSRP")
        );
    }

    /**
     * Tanca tots els recursos SQL oberts.
     */
    @Override
    public void close() throws Exception {
        if (pGetProduct != null) pGetProduct.close();
        if (pUpdateBuyPrice != null) pUpdateBuyPrice.close();
        if (pGetProductsByProductLine != null) pGetProductsByProductLine.close();
        if (pUpdateProductStock != null) pUpdateProductStock.close();
        if (cSInsertProduct != null) cSInsertProduct.close();
    }
}