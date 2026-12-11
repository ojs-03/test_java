package chap12.p11;

public class AbstractMain {

	public static void main(String[] args) {
		// 원래는 B클래스를 설계하고, A를 상속받아서 구현을통해 객체 생성
		B b = new B();

		// 추상클래스는 절대 스스로 객체를 생성할 수 없다
		// A a = new A()

		// 부모객체참조변수 = 자식객체번지
		A a = new B();
		a.abc(); // 부모에 있는 abc()불러지는게 아니고 자식abc()불러온다

		// 부모객체참조변수 = 자식(익명)객체번지
		A a2 = new A() {
			@Override
			public void abc() {
				System.out.println("추상메소드를 구현한 익명abc()함수 \n");
			}
		};
		
		a2.abc();

	}
}
