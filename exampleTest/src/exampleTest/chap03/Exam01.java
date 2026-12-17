package exampleTest.chap03;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		System.out.println("1.입력, 2.수정, 3.삭제, 4.조회, 7.종료");
		System.out.printf("메뉴번호선택: ");
		int no = Integer.parseInt(scan.nextLine());
		
		switch (no) {
		case 1: {
			System.out.println("1.입력메뉴");
			break;
		}
		case 2: {
			System.out.println("2.수정메뉴");
			break;
		}
		case 3: {
			System.out.println("3.삭제메뉴");
			break;
		}
		case 4: {
			System.out.println("4.조회메뉴");
			break;
		}
		case 7: {
			System.out.println("7.종료");
			break;
		}
		default:
			System.out.println("잘못입력하였음");
			break;
		}
	}

}
