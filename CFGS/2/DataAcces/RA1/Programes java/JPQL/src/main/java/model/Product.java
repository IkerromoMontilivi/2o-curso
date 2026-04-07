package model;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.*;

@Entity
@Table(name = "PRODUCTS")
@NamedQueries({
    @NamedQuery(
        name = "Product.getProduct",
        query = "SELECT p FROM Product p WHERE p.productCode = :code"
    ),
    @NamedQuery(
        name = "Product.updateStock",
        query = "UPDATE Product p SET p.quantityInStock = p.quantityInStock + :inc WHERE p.productCode = :code"
    )
})
public class Product implements Serializable {

    @Id
    @Column(name = "productCode")
    private String productCode;

    @Column(name = "productName")
    private String productName;

    @Column(name = "quantityInStock")
    private int quantityInStock;

    @Column(name = "productScale")
    private String productScale;

    @Column(name = "productVendor")
    private String productVendor;

    @Column(name = "productDescription")
    private String productDescription;

    @Column(name = "buyPrice")
    private double buyPrice;

    @Column(name = "MSRP")
    private double MSRP;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productLine")
    private ProductLine productLine;

    public Product() {
    }

    public Product(String productCode, String productName, int quantityInStock,
                   String productScale, String productVendor,
                   String productDescription, double buyPrice, double MSRP) {
        this.productCode = productCode;
        this.productName = productName;
        this.quantityInStock = quantityInStock;
        this.productScale = productScale;
        this.productVendor = productVendor;
        this.productDescription = productDescription;
        this.buyPrice = buyPrice;
        this.MSRP = MSRP;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public String getProductScale() {
        return productScale;
    }

    public void setProductScale(String productScale) {
        this.productScale = productScale;
    }

    public String getProductVendor() {
        return productVendor;
    }

    public void setProductVendor(String productVendor) {
        this.productVendor = productVendor;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public double getBuyPrice() {
        return buyPrice;
    }

    public void setBuyPrice(double buyPrice) {
        this.buyPrice = buyPrice;
    }

    public double getMSRP() {
        return MSRP;
    }

    public void setMSRP(double mSRP) {
        MSRP = mSRP;
    }

    public ProductLine getProductLine() {
        return productLine;
    }

    public void setProductLine(ProductLine productLine) {
        this.productLine = productLine;
    }

    @Override
    public String toString() {
        String codiLinia = productLine != null ? productLine.getIdProductLine() : "null";
        return "Product [productCode=" + productCode
                + ", productName=" + productName
                + ", quantityInStock=" + quantityInStock
                + ", productLine=" + codiLinia + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(productCode);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return Objects.equals(productCode, other.productCode);
    }
}