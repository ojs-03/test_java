package chap.p12;

public class StaticTest {

	public static void main(String[] args) {
		// 정적멤버함수는 정적멤버변수와, 정적멤버함수만 사용할 수 있다
//		int[] array = new int[] {10,20,30};
		printArray(new int[] { 11, 21, 31 });

	}
	// 정수형배열객체를 받는 정적멤버함수
	public static void printArray(int[]array) {
		for (int i = 0; i < array.length; i++) {
			System.out.printf("array[%d] = %d \n", i, array[i] );
		}
	}

}
