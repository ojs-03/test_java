package exampleTest.chap05;

public class Dog extends Animal {

//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	
//생성자(디생,매생,this통합,부모생성자책임), (static블럭)

	public Dog() {
		super();
	}

	public Dog(String name, int age) {
		super(name, age);
	}
	
	
	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	
//	@Override
//		public void setAge(int age) {
//			super.setAge(3);
//		}
	
	
	@Override
		public void setName(String name) {
			super.setName("강아지");
		}
	
	@Override
	public void sound() {
		System.out.println("멍멍");
	}

	public void fetch() {
		System.out.println("공을 가져옵니다");
	}
//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
//이너인터페이스(정적 이너인터페이스)
}
