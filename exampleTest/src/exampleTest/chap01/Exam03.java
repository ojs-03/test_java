package exampleTest.chap01;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("가로를 입력하세요 : ");
		double width = Double.parseDouble(scan.nextLine());

		System.out.print("세로를 입력하세요 : ");
		double height = Double.parseDouble(scan.nextLine());

		Squre ex = new Squre(width,height);
		System.out.println(ex.toString());
	}

}
