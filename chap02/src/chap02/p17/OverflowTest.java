package chap02.p17;

public class OverflowTest {

	public static void main(String[] args) {
		// 수의 범위에서 overflow가 발생되었을 때 계산방식
		// byte(1바이트 : -128 ~ 127)
		int intData = 128;
		byte byteData = (byte)intData;
				System.out.printf("byte byteData = %d \n", byteData);

	}

}
