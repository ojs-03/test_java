package chap10.prac;

public class Animal {

	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String name;
	private int age;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Animal() {
		this(null, 0);
	}

	public Animal(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public void eat() {
		System.out.print("사료를 먹습니다.");
	}
	public void sleep() {
		System.out.print("잠을 잡니다.");
	}

	@Override
	public String toString() {
		return "Animal [name=" + name + ", age=" + age + "]";
	}
	
	
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)

	// 이너인터페이스(정적 이너인터페이스)
}
