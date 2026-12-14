package chap13.p16;

public class MainTest {

	public static void main(String[] args) {
		// C객체를 생성, 멤버함수 cde함수 실행
		C c = new C();
		A a = new A() {
			
			@Override
			public void abc() {
				System.out.printf("오버라이딩된 익명 \n");
			}
		};
		
		c.cde( new A() {
			
			@Override
			public void abc() {
				System.out.printf("오버라이딩된 익명2 \n");
				
			}
		});

	}

}
