package chap16.p06;

public class Goods2 {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private Pencil pencil;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Goods2(Pencil pencil) {
		super();
		this.pencil = pencil;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))

	public Pencil getPencil() {
		return pencil;
	}

	public void setPencil(Pencil pencil) {
		this.pencil = pencil;
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)

}
