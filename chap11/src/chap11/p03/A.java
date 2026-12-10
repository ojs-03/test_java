package chap11.p03;

public class A {
	// 멤변(인멤,정멤,상수:명시적초기값)
	int a;
	final double PI = 3.142592;
	static final double PI2 = 3.141592;
	
	// 생성자(디생,매생,this통합,부모생성자책임)
	public A() {
		this(0);
	}
	public A(int a) {
		super();
		final int tk = 10;
		this.a = a;
	}
	
	// 멤함(인멤함,정멤함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public final void print() {
		System.out.println("오버라이딩 금지 print()");
		
	// 파이널 오버로드는 문제없음.
	}
	
}
