package model;

import java.util.List;

public class Comanda {
	private int orderNumber;
	private int customerNumber;
	private String customerName;
	private List<OrderDetail> detailComanda;
	private double grandTotal;
	
	public Comanda(int orderNumber, int customerNumber, String customerName, List<OrderDetail> detailComanda,
			double grandTotal) {
		super();
		this.orderNumber = orderNumber;
		this.customerNumber = customerNumber;
		this.customerName = customerName;
		this.detailComanda = detailComanda;
		this.grandTotal = grandTotal;
	}
	
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	public int getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(int customerNumber) {
		this.customerNumber = customerNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<OrderDetail> getDetailComanda() {
		return detailComanda;
	}
	public void setDetailComanda(List<OrderDetail> detailComanda) {
		this.detailComanda = detailComanda;
	}
	public double getGrandTotal() {
		return grandTotal;
	}
	public void setGrandTotal(double grandTotal) {
		this.grandTotal = grandTotal;
	}
	
	@Override
	public String toString() {
		return "Comanda [orderNumber=" + orderNumber + ", customerNumber=" + customerNumber + ", customerName="
				+ customerName + ", detailComanda=" + detailComanda + ", grandTotal=" + grandTotal + "]";
	}
	
	
}
