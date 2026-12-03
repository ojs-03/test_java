package chap03.p11;

public class LogicalOperator {

	public static void main(String[] args) {
		// 연산자 =(치환), <(비교), ++(후치증감) 연산자 우선순위 계산
		int num1 = 3 , num2 = num1 , num3 = num2;
		System.out.printf("num1 = %d num2 = %d num3 = %d \n",num1,num2,num3);
		
		// 매우중요 short circuit 기능
		boolean flag = true && num1++ > 6;
		System.out.printf("flag = %b, num1 = %d \n", flag, num1);
		
	}

}
