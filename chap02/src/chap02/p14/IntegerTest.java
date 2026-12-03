package chap02.p14;

public class IntegerTest {

	public static void main(String[] args) {
		// byte,short, int, long

		// byte : -128 ~ 127
		byte byteData = -128;
		System.out.printf("byteData = %d \n", byteData);

		// short : -32768 ~ 32767
		short shortData = 32767;
		System.out.printf("shortData = %d \n", shortData);

		// int : -2,147,483,648 ~ 2,147,483,647
		int intData = 2_147_483_647;
		System.out.printf("intData = %d \n", intData);

		// long : -9,223,372,036,854,775,808 ~ 9,223,372,036,854,775,807
		// long 해당되는 상수값은 ~ L을 표시함
		long longData = 9_223_372_036_854_775_807L;
		System.out.printf("longData = %d \n", longData);

		// 실수형변수 = 정수값 , 문제가 되지 않는다.
		// float 변수 = double 상수값은 못받는다.
		float floatdata = 2_147_483_647;
		double doubleData = 119_223_372_036_854_775_807.0;
		System.out.printf("doubleData = %15f \n", doubleData);

		// 정수형변수 = 실수값 , 문제가 되지 않는다.
		int intData2 = (int)1.1;
		System.out.printf("intData2 = %d \n", intData2);
	}

}
