package chap14.p20;

public class A {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int num;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public A() {
		this(0);
	}

	public A(int num) {
		super();
		this.num = num;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public void abc() throws InterruptedException {
		bcd();
	}

	public void bcd() throws InterruptedException {
		System.out.println("문자출력1");
		Thread.sleep(1000);
		System.out.println("문자출력2");
	}

	@Override
	public String toString() {
		return "A [num=" + num + "]";
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
