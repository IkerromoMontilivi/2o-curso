package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.persistence.*;

@Entity
@Table(name = "PRODUCTLINES")
public class ProductLine implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "PRODUCTLINE")
    private String idProductLine;

    @Column(name = "TEXTDESCRIPTION")
    private String descripcio;

    @OneToMany(mappedBy = "productLine",
               cascade = CascadeType.ALL,
               orphanRemoval = true,
               fetch = FetchType.LAZY)
    private List<Product> products = new ArrayList<Product>();

    public ProductLine() {
    }

    public ProductLine(String idProductLine, String descripcio) {
        this.idProductLine = idProductLine;
        this.descripcio = descripcio;
    }

    public String getIdProductLine() {
        return idProductLine;
    }

    public void setIdProductLine(String idProductLine) {
        this.idProductLine = idProductLine;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product p) {
        products.add(p);
        p.setProductLine(this);
    }

    public void removeProduct(Product p) {
        products.remove(p);
        p.setProductLine(null);
    }

    @Override
    public String toString() {
        return "ProductLine [idProductLine=" + idProductLine + ", descripcio=" + descripcio + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProductLine);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ProductLine other = (ProductLine) obj;
        return Objects.equals(idProductLine, other.idProductLine);
    }
}