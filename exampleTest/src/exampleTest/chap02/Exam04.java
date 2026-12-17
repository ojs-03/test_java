package exampleTest.chap02;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		// 값 입력받기
		Scanner scan = new Scanner(System.in);

		System.out.print("인원을 입력하세요 : ");
		String data1 = scan.nextLine();
		
		System.out.print("사탕 개수를 입력하세요 : ");
		String data2 = scan.nextLine();

		try {
			// 값 형변환
			int man = Integer.parseInt(data1);
			int candy = Integer.parseInt(data2);
			int give = candy / man;
			int left = candy % man;
			
			System.out.printf("인원수 : %d\n", man);
			System.out.printf("사탕 개수 : %d\n", candy);
			System.out.printf("인당 사탕수 : %d\n",give);
			System.out.printf("남는 사탕수 : %d\n",left);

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
