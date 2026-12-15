package chap14.p16;

public class AutoCloseMain2 {

	public static void main(String[] args) {
		// 자원해제

		try (A a = new A("특정파일")) {
			System.out.printf("%s \n", a.toString());
			a.printResoure();
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
	}

}
