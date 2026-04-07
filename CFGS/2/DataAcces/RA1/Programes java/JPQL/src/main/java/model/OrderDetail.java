package model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "ORDERDETAILS")

@NamedQueries({
    @NamedQuery(
        name = "OrderDetail.getDetailsFromOrder",
        query = "SELECT od FROM OrderDetail od WHERE od.id.orderId = :orderId"
    )
})

public class OrderDetail implements Serializable {

    @EmbeddedId
    private OrderDetailId id;

    @Column(name = "quantityOrdered")
    private Integer quantity;

    @Column(name = "priceEach")
    private double price;

    @Column(name = "orderLineNumber")
    private Integer line;

    public OrderDetail() {}

    public OrderDetail(OrderDetailId id, Integer quantity, double price, Integer line) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.line = line;
    }

    public OrderDetailId getId() {
        return id;
    }

    public void setId(OrderDetailId id) {
        this.id = id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getLine() {
        return line;
    }

    public void setLine(Integer line) {
        this.line = line;
    }

    @Override
    public String toString() {
        return "OrderDetail [id=" + id + ", quantity=" + quantity + ", price=" + price + ", line=" + line + "]";
    }
}