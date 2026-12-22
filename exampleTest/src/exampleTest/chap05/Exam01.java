package exampleTest.chap05;

public class Exam01 {

	public static void main(String[] args) {
		// 1. 배열 선언 (사이즈 :10)
		int[] intArray = new int[10];

		// 2. 반복문 사용해 1 ~ 10 까지 입력
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = i + 1;
			//= Math.random()*(100-10+1)+10);
		}
		//3. 반복문 사용해 배열 내용을 출력
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("intArray[%d] = %d\n",i ,intArray[i]);
		}
		
		System.out.println("The end");
	}

}
