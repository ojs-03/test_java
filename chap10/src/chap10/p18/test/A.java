package chap10.p18.test;

public class A {
	//멤변(인멤,정멤)
	private int m;
	
	//생성자(디생,매생,this통합,부모생성자책임)
	public A() {
		this(0);
	}

	public A(int m) {
		super();
		this.m = m;
	}

	
	//멤함(인멤함,정멤함,오버로딩,연산,출력,getter,setter)
	
	public int getM() {
		return m;
	}
	
	public void setM(int m) {
		this.m = m;
	}
	
	public void abc() {
		System.out.println("A클래스의 abc()함수 출력");
	}

	@Override
	public String toString() {
		return "A [m=" + m + "]";
	}
	
}
