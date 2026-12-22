package exampleTest.chap04;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		while (true) {
			System.out.println("원하는 별표 개수입력 : ");
			try {
				num = Integer.parseInt(scan.nextLine());
			} catch (Exception e) {
				System.out.println("숫자패턴이 아님");
				continue;
			}
			if (num >= 1) {
				break;
			}
		}
		System.out.println("올바른 숫자갑을 입력");
		for (int i = 0; i >= 1; i--) {
			// System.out.printf("%d\n", i + 1);
			for (int j = 0; j < i + 1; j++) {
				System.out.printf("%c", '*');
			}
			System.out.println();
		}
		System.out.println("The end");
	}

}
