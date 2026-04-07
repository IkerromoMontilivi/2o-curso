package model;
import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class OrderDetailId implements Serializable {

    @Column(name = "orderNumber")
    private Integer orderId;

    @Column(name = "productCode")
    private String productId;

    public OrderDetailId() {}

    public OrderDetailId(Integer orderId, String productId) {
        this.orderId = orderId;
        this.productId = productId;
    }


    @Override
	public String toString() {
		return "OrderDetailId [orderId=" + orderId + ", productId=" + productId + "]";
	}

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderDetailId that = (OrderDetailId) o;
        return Objects.equals(orderId, that.orderId) && 
               Objects.equals(productId, that.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, productId);
    }
}