package chap13.p10;

public class A {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int a = 3;

	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	
	
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void abc() {
		int b = 5;//지역변수
		//b = 10;
		
	// 지역클래스 : 멤버함수 안에 객체로 생성해서 사용
	// 지역클래스에서 지연변수를 사용하면? -> 1. 지역변수는 상수(final)가 됨
		class Local{
			//멤변, 생성자, 멤함수
			//2. 지역변수를 지역클래스에 멤버변수로 복사
			// ex)final int b = 5;
			void bcd() {
			System.out.printf("a = %d \n",a);	
			System.out.printf("b = %d \n",b);	
			
			}
		}
		//지역클래스를 객체를 생성해서 사용한다
		Local local = new Local();
		local.bcd();
	}
	
	public void abc2() {
		
	}
	
//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)

}
