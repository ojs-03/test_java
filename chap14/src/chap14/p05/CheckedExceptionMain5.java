package chap14.p05;

public class CheckedExceptionMain5 {

	public static void main(String[] args) {
		// 클래스 B를 설계하고 객체를 생성하고,생성된 객체를 clone(복사)를 진행
		B b = new B(20);
		B b2;
		try {
			b2 = (B) b.clone();
			b.setB(30);
			b2.setB(40);
			System.out.printf("b = %s \n", b.toString());
			System.out.printf("b2 = %s \n", b2.toString());
		} catch (CloneNotSupportedException e) {
			System.out.println("복사실패");
		}

		System.out.println("The end");
	}

}
