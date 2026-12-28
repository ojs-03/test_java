package exampleTest.chap08.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chap08.controller.BookContoller;
import exampleTest.chap08.model.Book;

public class BookView {
	// 멤변
	private BookContoller bc;
	private Scanner scan;

	// 생성자
	public BookView() {
		this.bc = new BookContoller();
		this.scan = new Scanner(System.in);
	}

	// 멤버함수
	public void bookMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.도서로드, 2.정보출력, 3.대여통계, 4.도서등급판별, 5검색, 6.종료\n");
			System.out.printf("->");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1.도서로드\n");
				bc.bookLoad();
				break;
			case 2:
				System.out.printf("2.정보출력\n");
				bookPrint();
				break;
			case 3:
				System.out.printf("3.대여통계\n");
				bookTotalAvr();
				break;
			case 4:
				System.out.printf("4.도서등급판별\n");
				bookGradePrint();
				break;
			case 5:
				System.out.printf("5검색\n");
				bookSearch();
				break;
			case 6:
				System.out.printf("6.종료\n");
				exitFlag = true;
				scan.close();
				break;
			default:
				System.out.printf("번호 입력오류\n");
				break;
			}
		}
	}

	// 2. 도서정보출력요청
	public void bookPrint() {
		List<Book> ls = bc.getLs();
		if (ls.size() <= 0) {
			System.out.printf("도서정보가 없습니다.\n");
			return;
		}
		for (Book book : ls) {
			System.out.printf("%s\n", book);
		}
	}

	// 3. 도서정보총계, 평균요청
	private void bookTotalAvr() {
		int total = bc.bookRenttotal();
		double average = bc.bookRentAverage();
		System.out.printf("전체도서 대여 횟수 합계 : %d\n", total);
		System.out.printf("전체도서 대여 횟수 평균 : %.2f\n", average);
	}

	// 4.도서등급 요청
	private void bookGradePrint() {
		String[] gradeArray = bc.bookGrade();
		for (String string : gradeArray) {
			System.out.printf("%s\n", string);
		}
	}

	// 5. 도서검색요청
	private void bookSearch() {
		System.out.print("검색할 책제목 ->");
		String title = scan.nextLine();
		List<Book> searchList = bc.bookSearch(title);
		if (searchList.size() <= 0) {
			System.out.printf("%s 책정보를 찾을 수 없음\n", title);
			return;
		}
		for (Book book : searchList) {
			System.out.printf("%s \n", book);
		}
	}
}
