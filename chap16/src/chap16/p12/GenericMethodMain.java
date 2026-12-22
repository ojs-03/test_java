package chap16.p12;

public class GenericMethodMain {

	public static void main(String[] args) {
		GenericMethod gm = new GenericMethod();

		String str = gm.<String>method1(new String("목요일"));
		System.out.printf("str = %s\n", str);

		boolean flag = gm.<Integer>method2(new Integer(10), new Integer(20));
		System.out.printf("flag = %b\n", flag);

		gm.<String, Integer>method3(new String("홍길동"), new Integer(100));

	}

}
