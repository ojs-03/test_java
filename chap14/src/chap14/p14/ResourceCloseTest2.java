package chap14.p14;

import java.io.IOException;
import java.io.InputStreamReader;

public class ResourceCloseTest2 {

	public static void main(String[] args) {
		// try with resource 사용해 지원반납
		int number = 0;
		
		try(InputStreamReader isr = new InputStreamReader(System.in)) {
			System.out.print("한문자 입력 : ");
			number = isr.read();
			System.out.printf("입력값은 : %d\n", number);
		} catch (IOException e) {
			System.out.println("입출력 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외 발생 %s\n", e.toString());
		} 
		System.out.println("The end");

	}

}
