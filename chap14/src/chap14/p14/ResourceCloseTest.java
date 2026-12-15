package chap14.p14;

import java.io.IOException;
import java.io.InputStreamReader;

public class ResourceCloseTest {

	public static void main(String[] args) {
		// finally 이용해 자원 반납
		InputStreamReader isr = null;
		int number = 0;
		try {
			isr = new InputStreamReader(System.in);
			System.out.print("한문자 입력 : ");
			number = isr.read();
			System.out.printf("입력값은 : %d\n", number);
		} catch (IOException e) {
			System.out.println("입출력 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외 발생 %s\n", e.toString());
		} finally {
			if (isr != null) {
				try {
					isr.close();
				} catch (IOException e) {
					System.out.println("입출력 반납에 예외발생");
				}
			}
			System.out.println("The end");
		}

	}

}
