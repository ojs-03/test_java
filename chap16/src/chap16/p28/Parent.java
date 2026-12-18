package chap16.p28;

public class Parent {
	// 메소드(인스턴스->제네릭) , 타입범위제한
	public <T extends Number> void print(T t) {
		System.out.println(t.toString());
	}
}

class Child extends Parent{
	
}