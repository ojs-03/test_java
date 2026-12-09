package chap10.p18.test;

public class MainTest {

	public static void main(String[] args) {
		// B객체생성(부모 A객체가 생성되고, 자식객체 B생성)
		
		B b= new B(0,0);

		System.out.println(b.getM());
		System.out.println(b.getN());
		
		b.abc();
		b.dfg();
		
		System.out.println(b.toString());
	}

}
