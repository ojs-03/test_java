package chap13.p14;

public class A1 {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private C c = new B();
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void abc() {
		c.bcd();
	}
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	class B implements C{

		@Override
		public void bcd() {
			System.out.printf("이너클래스 자식의 오버라이딩된 1번 bcd() \n");
			
		}
		
	}
}
