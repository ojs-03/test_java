package chap16.p08;

public class Generic2 {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private Object obj1;
	private Object obj2;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Generic2() {
		this.obj1 = null;
		this.obj2 = null;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public Object getObj1() {
		return obj1;
	}

	public void setObj1(Object obj1) {
		this.obj1 = obj1;
	}

	public Object getObj2() {
		return obj2;
	}

	public void setObj2(Object obj2) {
		this.obj2 = obj2;
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
