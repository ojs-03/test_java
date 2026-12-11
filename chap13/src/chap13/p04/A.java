package chap13.p04;

public class A {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int a = 10;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public A() {
		this(0);
	}

	public A(int a) {
		super();
		this.a = a;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	@Override
	public String toString() {
		return "A [a=" + a + "]";
	}

	// 멤버이너클래스(인스턴스/정적 이너클래스)
	class InnerA {
		// 멤버변수
		private int innerA = 20;
		private int a = 30;

		// 디생. 매생, 디스통합, 부모생성자 책임
		public InnerA() {
			super();
		}

		// 멤버함수
		public String innerFnc() {
			return ("Inner 안에 있는 innerFnc() 함수입니다.");
		}

		public void bcd() {
			System.out.printf("Inner a = %d \n", a);
			System.out.printf("Inner a = %d \n", this.a);
			System.out.printf("Outer a = %d \n", A.this.a);
			System.out.printf("Outer getA() = %d \n", getA());
			System.out.printf("InnerA innerA = %d \n", innerA);
			System.out.printf("InnerA innerFnc = %s \n", innerFnc());
		}
	}
	// 지역 이너클래스

}
