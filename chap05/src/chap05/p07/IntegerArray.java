package chap05.p07;

public class IntegerArray {

	public static void main(String[] args) {
		// 정수형 배열객체타입을 선언
		int[] intArray = new int[3];
		//0,1,2번에 각각 10,20,30 입력
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = i+3;
		}
		
		
		System.out.println();
		// 0 ~ 2 for 사용
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("int[%d] = %d \n", i,intArray[i]);
			
		}
	}

}
