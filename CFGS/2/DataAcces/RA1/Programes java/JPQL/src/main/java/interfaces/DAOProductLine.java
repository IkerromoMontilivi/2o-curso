package interfaces;

import java.util.List;
import model.Product;
import model.ProductLine;

public interface DAOProductLine {

    public boolean CreateProductLine(ProductLine pl);

    public boolean UpdateProductLine(ProductLine inputProductLine);

    public boolean DeleteProductLine(ProductLine productLine2Delete);

    public ProductLine FindById(String codi);

    public boolean CreateProductLineWithProducts(ProductLine pl, List<Product> products);
}