package exmampleTest.chap04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		// 무한루프
		while (true) {

			// 1. 사용자에게 0이상 수를 입력받는다
			System.out.print("1 이상 숫자 입력");
			try {
				num = Integer.parseInt(scan.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("올바른데이터입력해주세요");
				continue;
			}

			if (num >= 1) {
				break;
			}
			System.out.println("1이상의 숫자를 입력.");
		}

		for (int i = num; i >= 1; i--) {
			System.out.printf("%5d", i);
		}

		System.out.println("\n프로그램종료");
	}

}
