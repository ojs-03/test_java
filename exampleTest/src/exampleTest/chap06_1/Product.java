package exampleTest.chap06_1;

import java.util.Objects;

public class Product implements Comparable<Product> {

	// 멤변(인멤) : 가격, 브랜드, 상품명, 상품코드
	private int no;
	private String brand;
	private String product;
	private int price;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Product() {
		this(0, null, null, 0);
	}

	public Product(int no, String brand, String product, int price) {
		super();
		this.no = no;
		this.brand = brand;
		this.product = product;
		this.price = price;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.no);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.no == product.no;
	}

	@Override
	public int compareTo(Product product) {
		return this.no - product.no;
	}

	@Override
	public String toString() {
		return "Product [no=" + no + ", brand=" + brand + ", product=" + product + ", price=" + price + "]";
	}

	public void information() {
		System.out.println(this.toString());
	}

}
