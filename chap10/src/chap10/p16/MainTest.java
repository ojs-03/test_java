package chap10.p16;

public class MainTest {

	public static void main(String[] args) {
		//1. 부모는 모든 자식의 번지를 받는다
		A a1 = new A();
		A a2 = new B();
		A a3 = new C();
		B b1 = new C();

		//2. 자식은 모든 부모의 번지를 받을 수 없다
		// C c1 = new B();
		// C c2 = new A();
		// B b2 = new A();
		
		//2. 자식은 모든 부모의 번지를 받을 수 없는데
		//다운캐스팅이 가능하면 받을 수 있다
		A a4 = new B();
		B b2 = (B)a4;
		
	}

}
