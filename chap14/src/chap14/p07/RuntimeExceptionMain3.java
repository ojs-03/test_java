package chap14.p07;

import java.util.Arrays;
import java.util.Iterator;

public class RuntimeExceptionMain3 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생

		int[] array = new int[] { 1, 2, 3 };
		try {

			for (int i = 0; i < array.length + 1; i++) {
				System.out.printf("array[%d] = %d\n", i, array[i]);
			}
			System.out.println("정상");

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열 예외 발생");
			System.out.println(Arrays.toString(array));
		} catch (Exception e) {
			System.out.println("예외 발생");
		}

		System.out.println("The end");
	}

}
