package chap02.p19;

public class DataOperator {

	public static void main(String[] args) {
		// int = byte + byte
		byte byteData1 = 10;
		byte byteData2 = 20;
		int intSum = byteData1 + byteData2;
		System.out.printf("%d = %d + %d \n" , intSum, byteData1, byteData2);
		
		
		// int = byte + byte
		short shortData1 = 10;
		short shortData2 = 20;
		int intSum2 = shortData1 + shortData2;
		System.out.printf("%d = %d + %d \n" , intSum2, shortData1, shortData2);
		
		
		// 자바 int = int + int
		// js에서는
		float floatData1 = 10 / -3;
		System.out.printf("%f = %d + %d \n" , floatData1, 10, 3);
		
		
	}

}
