package exampleTest.chap08.model;

import java.util.Objects;

public class Book implements Comparable<Book> {
	// 멤변
	private int bookNo;
	private String title;
	private String genre;
	private int rentCount;

	// 디생,매생,this통합,
	public Book() {
		this(0, null, null, 0);
	}

	public Book(int bookNo, String title, String genre, int rentCount) {
		super();
		this.bookNo = bookNo;
		this.title = title;
		this.genre = genre;
		this.rentCount = rentCount;
	}

	// 멤함겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getBookNo() {
		return bookNo;
	}

	public void setBookNo(int bookNo) {
		this.bookNo = bookNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public int getRentCount() {
		return rentCount;
	}

	public void setRentCount(int rentCount) {
		this.rentCount = rentCount;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.bookNo);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Book)) {
			return false;
		}
		Book book = (Book) obj;
		return this.bookNo == book.bookNo;
	}

	@Override
	public String toString() {
		return "[" + bookNo + ", " + title + ", " + genre + "," + rentCount + "]";
	}

	@Override
	public int compareTo(Book book) {
		return this.bookNo - book.bookNo;
	}

}
