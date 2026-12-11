package chap12.p11;

public class B extends A {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	
	
  //생성자(디생,매생,this통합,부모생성자책임)
	public B() {
		super();
	}
	
  //멤함(인멤함,정멤함,추상함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	@Override
	public void abc() {
		System.out.println("추상메소드를 구현한 abc()함수 \n");

	}




}
