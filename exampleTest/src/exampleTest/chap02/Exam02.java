package exampleTest.chap02;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// 값 입력받기
		Scanner scan = new Scanner(System.in);

		System.out.print("숫자을 입력하세요 : ");
		String data = scan.nextLine();

		try {
			// 값 형변환
			int num = Integer.parseInt(data);

			if (num % 2 != 0) {
				System.out.println("홀수입니다.");
			} else {
				System.out.println("짝수입니다.");
			}

		} catch (NumberFormatException e) {
			System.out.println("숫자를 다시입력해주세요");
		} catch (Exception e) {
			System.out.println("에러 발생");
		}
		if (scan != null) {
			scan.close();
		}
	}

}
