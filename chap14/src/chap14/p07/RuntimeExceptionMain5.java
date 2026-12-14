package chap14.p07;


public class RuntimeExceptionMain5 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생
		String str = null;
		try {
			System.out.printf("str 2번째 위치 값 = %c",str.charAt(1));
			System.out.println("정상");
			
		} catch (NullPointerException e) {
			System.out.println("널포인터 예외발생");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		 
		System.out.println("The end");
	}

	
}
