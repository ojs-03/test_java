package chap10.p59;

public class MainTest {

	public static void main(String[] args) {
		// A객체끼리 비교
		A a1 = new A(20, 100,"ㄱㄱㄱ");
		A a2 = new A(20, 100,"ㄱㄱㄱ");
		System.out.println(a1);
		System.out.println(a2);
		
		System.out.println( a1 == a2 );
		System.out.println( a1.equals(a2));
	}

}
