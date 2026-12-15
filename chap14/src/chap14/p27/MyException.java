package chap14.p27;

public class MyException extends Exception {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String message;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public MyException() {
		this(null);
	}

	public MyException(String message) {
		super(message);
		this.message = message;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
