package chap13.p19;

public class A {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
	public static interface B{
	//멤변(정적멤버상수:명시적초기값)
	//생성자없음(힙영역 객체를 만들수 없다)
	//멤함(추상메소드,디폴트메서드, 정적메소드)
		public abstract void bcd();
	}
}
