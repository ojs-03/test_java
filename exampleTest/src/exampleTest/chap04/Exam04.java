package exmampleTest.chap04;

import java.util.Scanner;

// *이 출력되도록 구현
public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		while (true) {
			// 별표의 갯수입력(1개이상 입력 요청)
			System.out.print("별표정수입력(1이상) : ");
			try {
				num = Integer.parseInt(scan.nextLine());
			} catch (Exception e) {
				System.out.println("숫자패턴이 아닙니다");
				continue;
			}
			if (num >= 1) {
				break;
			}
			System.out.println("올바른숫자값을 입력해주세요");
		}
		System.out.printf("별표갯수 : %d \n", num);
		for (int i = 0; i < num; i++) {
			System.out.printf("%d\n", i + 1);
			// 1 => 별표 1개 ... 3 => 별표 3개
			for (int j = 0; j < i + 1; j++) {
				System.out.printf("%c",'*');
			}
			System.out.println();
		}

		System.out.println("The end");
	}

}
