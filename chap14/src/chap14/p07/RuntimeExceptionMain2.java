package chap14.p07;

public class RuntimeExceptionMain2 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생
		// 형변환 예외처리
		// 부 = 부 (자기자신 = 자기자신객체)
		try {
			// 부 = 자 
			A a = new B();
			// 자식 = 부모(
			B b = (B)a;
			System.out.println("형변환 성공");
		} catch (ClassCastException e) {
			System.out.println("형변환 예외 발생");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		System.out.println("The end");
	}

}
