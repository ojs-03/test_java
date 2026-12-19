package chap10.prac;

public class Cat extends Animal {

	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String act;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Cat() {
		this(null, null, 0);
	}

	public Cat(String act, String name, int age) {
		super(name, age);
		this.act = act;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getAct() {
		return act;
	}

	public void setAct(String act) {
		this.act = act;
	}

	@Override
	public String toString() {
		String strData = String.format("name : %s,age = %d", super.getName(), super.getAge());
		return "Cat [act=" + act +"," +strData+"]";
	}

	
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)

}
