package model;

public class OrderDetail {
	private String productCode;
	private String productDescription;
	private int quantityOrdered;
	private double priceEach;
	
	public OrderDetail(String productCode, String productDescription, int quantityOrdered, double priceEach) {
		super();
		this.productCode = productCode;
		this.productDescription = productDescription;
		this.quantityOrdered = quantityOrdered;
		this.priceEach = priceEach;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public int getQuantityOrdered() {
		return quantityOrdered;
	}

	public void setQuantityOrdered(int quantityOrdered) {
		this.quantityOrdered = quantityOrdered;
	}

	public double getPriceEach() {
		return priceEach;
	}

	public void setPriceEach(double priceEach) {
		this.priceEach = priceEach;
	}

	@Override
	public String toString() {
		return "OrderDetail [productCode=" + productCode + ", productDescription=" + productDescription
				+ ", quantityOrdered=" + quantityOrdered + ", priceEach=" + priceEach + "]";
	}
	
	
}
