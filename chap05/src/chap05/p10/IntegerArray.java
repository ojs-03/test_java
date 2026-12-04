package chap05.p10;

public class IntegerArray {

	public static void main(String[] args) {
		// 정수형배열객체타입 선언, 선언시 초기값을 등록
//		int[] intArray = new int[] {10,20,30};
//		int[] intArray = {10,20,30};
		int[] intArray = null;
		intArray = new int[] {10,20,30};
		
		
		// 정수형배열을 출력
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("int[%d]=%d \n",i,intArray[i]);
		}
	}

}
