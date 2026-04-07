package model;

public class Product {
	private String productCode;
	private String productName;
	private String productDescription;
	private String productLine;
	private String productScale;
	private String productVendor;
	private int quantityStock;
	private double buyPrice;
	private double MSRP;
	public Product(String productCode, String productName, String productDescription, String productLine,
			String productScale, String productVendor, int quantityStock, double buyPrice, double mSRP) {
		super();
		this.productCode = productCode;
		this.productName = productName;
		this.productDescription = productDescription;
		this.productLine = productLine;
		this.productScale = productScale;
		this.productVendor = productVendor;
		this.quantityStock = quantityStock;
		this.buyPrice = buyPrice;
		MSRP = mSRP;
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
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public String getProductLine() {
		return productLine;
	}
	public void setProductLine(String productLine) {
		this.productLine = productLine;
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
	public int getQuantityStock() {
		return quantityStock;
	}
	public void setQuantityStock(int quantityStock) {
		this.quantityStock = quantityStock;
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
	@Override
	public String toString() {
		return "Product [productCode=" + productCode + ", productName=" + productName + ", productDescription="
				+ productDescription + ", productLine=" + productLine + ", productScale=" + productScale
				+ ", productVendor=" + productVendor + ", quantityStock=" + quantityStock + ", buyPrice=" + buyPrice
				+ ", MSRP=" + MSRP + "]";
	}
	
	
}
