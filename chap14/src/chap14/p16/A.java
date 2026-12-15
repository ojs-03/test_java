package chap14.p16;

public class A implements AutoCloseable {

	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String resource;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public A() {
		this(null);
	}

	public A(String resource) {
		super();
		this.resource = resource;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getResource() {
		return resource;
	}

	@Override
	public String toString() {
		return "A [resource=" + resource + "]";
	}

	public void setResource(String resource) {
		this.resource = resource;
	}

	public void printResoure() throws Exception {
		System.out.printf("my print : %s\n", resource);
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
	@Override
	public void close() throws Exception {
		if (this.resource != null) {
			this.resource = null;
			System.out.println("자원 해제 완료");
		}

	}

}
