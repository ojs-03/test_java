package practice01;

public class Test02 {

	public static void main(String[] args) {
		// 지역변수 연습
		
		int num1 = 10;
		{
			int num2 = 30;
			System.out.printf("num1=%d \n", num1);
			System.out.printf("num2=%d \n", num2);
		}
		System.out.printf("num1=%d \n", num1);
//		System.out.printf("num 2 %d \n", num2);

	}

}
