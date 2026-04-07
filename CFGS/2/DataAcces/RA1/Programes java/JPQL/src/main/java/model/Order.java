package model;

import javax.persistence.*;

@Entity
@Table(name = "ORDERS")

@NamedQuery(
    name = "Order.getOrder",
    query = "SELECT o FROM Order o WHERE o.orderNumber = :id"
)

public class Order {

    @Id
    @Column(name = "orderNumber")
    private int orderNumber;

    @Column(name = "status")
    private String status;

    public Order() {}

    public Order(int orderNumber, String status) {
        this.orderNumber = orderNumber;
        this.status = status;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

	@Override
	public String toString() {
		return "Order [orderNumber=" + orderNumber + ", status=" + status + "]";
	}
}