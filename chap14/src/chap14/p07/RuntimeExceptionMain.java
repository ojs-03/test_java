package chap14.p07;

public class RuntimeExceptionMain {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생
		// ArithmeticException : 연산제외

		try {
			int data = 3 / 0;
			System.out.printf("data = %d \n", data);
		} catch (RuntimeException e) {
			System.out.println("연산오류 발생");
		} catch (Exception e) {
			System.out.println("오류 발생");
		}

	}

}
