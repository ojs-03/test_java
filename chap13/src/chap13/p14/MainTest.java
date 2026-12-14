package chap13.p14;

public class MainTest {

	public static void main(String[] args) {
		A1 a1 = new A1();
		a1.abc();

		A2 a2 = new A2();
		a2.abc();
		
		
		System.out.println();
		B b = new B();
		b.bcd();
		b.cde();
		
		
		System.out.println();
		C c =new B();
		c.bcd();
		
		
		System.out.println();
		C c1 = new C() {
			
			@Override
			public void bcd() {
				System.out.printf("자식의 오버라이딩된 bcd()\n");
				cde();
			}
			public void cde() {
				System.out.printf("B객체의 멤버함수 cde()\n");
			}
		};
		c1.bcd();
	}

}
