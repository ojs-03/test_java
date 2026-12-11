package chap12.p15;

public class InterfaceMain {

	public static void main(String[] args) {
		// 인터페이스에 있는 상수값 출력
		System.out.printf("A_DATA = %d \n", A.A_DATA);
		System.out.printf("B_DATA = %d \n", B.B_DATA);

		// 상수에 값을 저장해도 되지 않음
		// A.A_DATA = 10;
		// B.B_DATA = 20;

		//C객체를 만들고 추상메소드를 콜
		C c = new C();
		c.abc();
		c.bcd();
		
		//부모 인터페이스가(A) 자식(C)객체 주소를 받을 수 있다
		A a = c;
		a.abc();
		
		//A 인터페이스 익명이너클래스 사용이 가능
		A a2 = new A() {
			
			@Override
			public void abc() {
				System.out.println("A인터페이스를 익명으로 구현한 함수");
			}
		};
		a2.abc();
				
	}

}
