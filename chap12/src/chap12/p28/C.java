package chap12.p28;

// A 인터페이스를 구현한 50명중에 한명(C)
public class C implements A, B {

	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)

	// 생성자(디생,매생,this통합,부모생성자책임)
	public C() {
		super();
		// TODO Auto-generated constructor stub
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))

	@Override
	public void bcd() {
		System.out.println("B 인터페이스 추상 메소드를 구현한 함수");
	}
	
	@Override
	public void abc() {
		System.out.println("A 인터페이스 추상 메소드를 구현한 함수");
	}
	
	@Override
	public void append() {
		A.super.append();
		System.out.printf("default함수를 오버라이드한 함수\n");
	}
	
}
