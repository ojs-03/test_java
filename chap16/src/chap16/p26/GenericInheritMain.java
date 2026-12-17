package chap16.p26;

public class GenericInheritMain {

	public static void main(String[] args) {
		Parent<String> p = new Parent();
		p.setT("홍길동");
		String str = p.getT();
		System.out.printf("str = %s\n", str);

		Child<String> child = new Child();
		child.setT("저길동");
		String str2 = child.getT();
		System.out.printf("str2 = %s\n", str2);
		
		Child2<String, Integer> child2 = new Child2<>();
		child2.setT("구길동");
		child2.setV(new Integer(10));
		String str3 = child2.getT();
		Integer i = child2.getV();
		System.out.printf("str2 = %s\n", str3);
		System.out.printf("i = %d\n", i);
		
		System.out.println("The end");
	}

}
