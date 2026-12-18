package chap16.p28;

public class GenericInheritMain {

	public static void main(String[] args) {
		// 부모클래스 선언, 제네릭 함수 사용
		Parent p = new Parent();
		p.print(new Integer(10));
		p.print(20);
		
		//p.<String>print(new String("abc"));
		// 자식클래스 선언, 제네릭 함수 사용
		Child c = new Child();
		c.print(30);
	}

}
