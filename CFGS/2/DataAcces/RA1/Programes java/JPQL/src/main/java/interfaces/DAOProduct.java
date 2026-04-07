package interfaces;

import java.sql.SQLException;
import java.util.List;

import model.Product;
import model.ProductLine;

public interface DAOProduct {

    public Product GetProduct(String codiArticle) throws SQLException;

    public boolean UpdateStock(String codiArticle, int increment) throws SQLException;

    public List<Product> GetProductsFromProductLineLazy(String productLineCode) throws SQLException;

    public List<Product> GetProductsFromProductLineJoinFetch(String productLineCode) throws SQLException;

    public ProductLine GetProductLineFromProductCode(String codiProducte) throws SQLException;

    public int GetProductCountOfProductLine(String codiProductLine) throws SQLException;

    public boolean AddProduct(Product p, ProductLine pl) throws SQLException;

    public boolean DeleteProduct(ProductLine pl, Product p) throws SQLException;

    public boolean DeleteProduct(String productCode) throws SQLException;
}