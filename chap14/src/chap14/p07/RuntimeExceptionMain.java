package chap14.p07;

import java.util.Scanner;

public class RuntimeExceptionMain {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생
		// ArithmeticException : 연산제외
		Scanner scan = new Scanner(System.in); 
			
		
		try {
			int data = 3 / 1;
			System.out.printf("data = %d \n", data);
		} catch (RuntimeException e) {
			System.out.println("연산오류 발생");
		} catch (Exception e) {
			System.out.println("오류 발생");
		} finally {
			if (scan != null) {
				scan.close();
			}
			System.out.println("예외 발생 유무 상관없이 실행");
		}

	}

}
