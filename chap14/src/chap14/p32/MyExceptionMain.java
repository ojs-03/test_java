package chap14.p32;

public class MyExceptionMain {

	public static void main(String[] args) {
		// A객체를 생성, 만든 예외처리방식 활용

		try {
			A a = new A(90);
			a.checkScore();

			a.setScore(1110);
			//a.checkScore();

			a.setScore(-10);
			a.checkScore();
		} catch (MinusException | OverException e) {
			System.out.printf("message : %s\n", e.getMessage());
			System.out.printf("message : %s\n", e.toString());
			e.printStackTrace();
		} catch (Exception e) {
			System.out.printf("message : %s\n", e.getMessage());
			System.out.printf("message : %s\n", e.toString());
			e.printStackTrace();
		}

	}

}
