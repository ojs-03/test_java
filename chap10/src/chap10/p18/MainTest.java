package chap10.p18;

public class MainTest {

	public static void main(String[] args) {
		// B객체생성(부모 A객체가 생성되고, 자식객체 B생성)
		B b = new B(10,20);

		System.out.println(b.getM());
		System.out.println(b.getN());
		
		b.abc();
		b.bcd();
		
		System.out.println(b.toString());
		
	}

}
