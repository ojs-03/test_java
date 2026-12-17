package exampleTest.chap02;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 키보드로 값 입력받기
		Scanner scan = new Scanner(System.in);
		System.out.print("숫자 입력 : ");
		String data = scan.nextLine();
		
		//System.out.print("숫자 입력 : ");
		//int num = scan.nextInt();
		
		
		
		try {
			// 받은 문자열을 정수로 변환
			int num = Integer.parseInt(data);
			
			// 숫자 양주,음수,0 결과 출력
			if (num > 0) {
				System.out.println("양수 입니다.");
			} else if (num < 0) {
				System.out.println("음수 입니다.");
			} else {
				System.out.println("0 입니다.");
			}
			
		} catch (NumberFormatException e) {
			System.out.println("숫자를 다시 입력하세요");
		} catch (Exception e) {
			System.out.println("에러 발생");
		}
		if (scan != null) {
			scan.close();
		}

	}

}
