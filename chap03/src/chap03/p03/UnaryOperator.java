package chap03.p03;

public class UnaryOperator {

	public static void main(String[] args) {
		// 전치증감연산자 ++a : 자신의값의 + 1 저장
		int num = 10;
		int data = ++num;        // num = num + 1;
		System.out.printf("num = %d ,data = %d \n",num,data);

		
		//후치증감연산자 b++ : 자신의값의 + 1 저장
		int num2 = 10;
		int data2 = num2++;      // num2 = num2 + 1;
		System.out.printf("num2 = %d , data2 = %d\n",num2,data2);
	}

}
