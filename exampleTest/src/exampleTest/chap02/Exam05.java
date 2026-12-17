package exampleTest.chap02;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);

		System.out.println("나이를 입력: ");
		String data = scan.nextLine();

		
		try {
			int age = Integer.parseInt(data);
			
			if (age > 0 && age <= 13) {
				System.out.printf("나이 : %d \n어린이", age);
			} else if (age > 13 && age <= 19) {
				System.out.printf("나이 : %d \n청소년", age);
			} else if (age > 19 && age <= 120) {
				System.out.printf("나이 : %d \n성인", age);
			} else {
				System.out.println("나이를 다시 입력해주세요");
			}
		} catch (NumberFormatException e) {
			System.out.println("넘버 포맷 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외 발생 : %s",e.toString());
		} finally {
			if (scan != null) {
				scan.close();
			}
		}
		

		
	}

}
