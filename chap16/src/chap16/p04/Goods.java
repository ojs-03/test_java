package chap16.p04;

public class Goods {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private Object object;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Goods(Object object) {
		super();
		this.object = object;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public Object getObject() {
		return object;
	}

	public void setObject(Object object) {
		this.object = object;
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)

}
