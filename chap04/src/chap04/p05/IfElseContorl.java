package chap04.p05;

public class IfElseContorl {

	public static void main(String[] args) {
		// if(){} else{}
		if (5 > 3) {
			System.out.printf("%s \n", "실행1");
		} else {
			System.out.printf("%s \n", "실행2");
		}
		int num1 = 10, num2 = 5, num3 = 0;
		
		if (num1 > num2) {
			num3 = 20;
		} else {
			num3 = 30;
		}
		
		
		// 삼항연산자
		num3 = (num1 > num2)?(20):(30);
		
		System.out.printf("num1 = %d, num2 = %d, num3 =%d \n", num1, num2, num3);
		
		System.out.printf("%s \n", "the end");
	}

}
