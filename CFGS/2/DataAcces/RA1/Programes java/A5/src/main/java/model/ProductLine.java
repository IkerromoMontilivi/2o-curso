package model;

public class ProductLine {
	private String prodcuctLine;
	private String productDescription;
	public ProductLine(String prodcuctLine, String productDescription) {
		super();
		this.prodcuctLine = prodcuctLine;
		this.productDescription = productDescription;
	}
	public String getProductLine() {
		return prodcuctLine;
	}
	public void setProductLine(String prodcuctLine) {
		this.prodcuctLine = prodcuctLine;
	}
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	@Override
	public String toString() {
		return "ProductLine [prodcuctLine=" + prodcuctLine + ", productDescription=" + productDescription + "]";
	}
	
	

}
