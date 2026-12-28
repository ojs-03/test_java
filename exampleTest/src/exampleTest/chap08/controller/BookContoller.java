package exampleTest.chap08.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chap08.model.Book;

public class BookContoller {
	// 멤변
	private List<Book> ls;
	private static final int CUT_LINE = 30;

	// 생성자
	public BookContoller() {
		ls = new ArrayList<Book>();
	}

	// 멤함(겟터)
	public List<Book> getLs() {
		return ls;
	}

	// 멤버함수(뷰요청-> 모델 데이터 통해 연산 -> 뷰리턴)
	public void bookLoad() {
		ls.add(new Book(1, "자바의정석", "it", 45));
		ls.add(new Book(2, "혼공c언어", "it", 15));
		ls.add(new Book(3, "피프티피플", "소설", 50));
		ls.add(new Book(4, "꿈백화점", "소설", 35));
		ls.add(new Book(5, "삼국지", "역사", 10));
		ls.add(new Book(5, "우리가좋아하는자바", "it", 10));
	}

	// 3. 도서 렌트 총계요청
	public int bookRenttotal() {
		int total = 0;
		for (Book book : ls) {
			total = total + book.getRentCount();
		}
		return total;
	}

	// 3/ 도서 렌트 평균요청
	public double bookRentAverage() {

		return (double) this.bookRenttotal() / ls.size();
	}

	// 4. 도서정보등급요청
	public String[] bookGrade() {
		String[] gradeArray = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Book book = ls.get(i);
			if (book.getRentCount() >= CUT_LINE) {
				gradeArray[i] = String.format("%s 도서 베스트셀러", book.getTitle());
			} else {
				gradeArray[i] = String.format("%s 일반도서", book.getTitle());
			}
		}
		return gradeArray;
	}

	// 5. 도서검색요청
	public List<Book> bookSearch(String title) {
		List<Book> searchList = new ArrayList<Book>();
		for (Book book : ls) {
			if (book.getTitle().contains(title)) {
				searchList.add(book);
			}
		}
		return searchList;
	}
}
