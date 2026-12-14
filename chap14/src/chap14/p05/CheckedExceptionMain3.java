package chap14.p05;

import java.io.IOException;
import java.io.InputStreamReader;

public class CheckedExceptionMain3 {

	public static void main(String[] args) {
		// IOException 입력,출력 예외 발생
		InputStreamReader isr = new InputStreamReader(System.in);
		try {
			System.out.print("데이터입력");
			int data = isr.read();
			System.out.printf("data = %d \n",data);
			
		} catch (IOException e) {
			System.out.println("문제발생");
		}
		System.out.println("The end");
	}

}
