package chap11.p09;

public abstract class Animal {

	// 멤변(인멤,정멤,상수:명시적초기값)
	private int no;

	// 생성자(디생,매생,this통합,부모생성자책임)
		public Animal() {
		this(0);
	}
		
	public Animal(int no) {
		super();
		this.no = no;
	}

	// 멤함(인멤함,정멤함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	
	public int getNo() {
		return no;
	}
	
	public void setNo(int no) {
		this.no = no;
	}
	
	@Override
	public String toString() {
		return "Animal [no=" + no + "]";
	}

	// 추상메소드
	public abstract void cry();


}