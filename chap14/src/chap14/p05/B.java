package chap14.p05;

public class B {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int b;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public B() {
		this(0);
	}

	public B(int b) {
		super();
		this.b = b;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	@Override
	public String toString() {
		return "B [b=" + b + "]";
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
