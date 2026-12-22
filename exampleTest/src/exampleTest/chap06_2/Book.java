package exampleTest.chap06_2;

import java.util.Objects;

public class Book implements Comparable<Book> {
	private String title;
	private String publis;
	private String author;
	private int price;
	private double discount;

	public Book() {
		this(null, null, null, 0, 0);
	}

	public Book(String title, String publis, String author, int price, double discount) {
		super();
		this.title = title;
		this.publis = publis;
		this.author = author;
		this.price = price;
		this.discount = discount;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPublis() {
		return publis;
	}

	public void setPublis(String publis) {
		this.publis = publis;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	@Override
	public String toString() {
		String total = String.format(" total = %.2f", price * (100.0 - discount) / 100);
		return "Book [title=" + title + ", publis=" + publis + ", author=" + author + ", price=" + price + ", discount="
		    + discount + "," + total + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.title);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Book)) {
			return false;
		}
		Book book = (Book) obj;
		return this.title.equals(book.title);
	}

	@Override
	public int compareTo(Book book) {
		return this.title.compareTo(book.title);
	}

	public void inform() {
		System.out.println(this.toString());
	}
}
