package exampleTest.chap06;

import java.util.Objects;

public class Product implements Comparable<Product> {

	// 멤변(인멤) : 가격, 브랜드, 상품명, 상품코드
	private int ProductCode;
	private String brand;
	private String productName;
	private int price;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Product() {
		this(0, null, null, 0);
	}

	public Product(int productCode, String brand, String productName, int price) {
		super();
		ProductCode = productCode;
		this.brand = brand;
		this.productName = productName;
		this.price = price;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductCode() {
		return ProductCode;
	}

	public void setProductCode(int productCode) {
		ProductCode = productCode;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.ProductCode);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.ProductCode == product.ProductCode;
	}

	@Override
	public String toString() {
		return "Product [price=" + price + ", brand=" + brand + ", productName=" + productName + ", ProductCode="
		    + ProductCode + "]";
	}

	public void information() {
		System.out.println(this.toString());
	}

	@Override
	public int compareTo(Product product) {

		return this.ProductCode - product.ProductCode;
	}

}
