package chap10.p27;

public class A {

	//멤변(인멤,정멤)
	private int aData;
	
  //생성자(디생,매생,this통합,부모생성자책임)
	public A() {
		this(0);
	}
	public A(int aData) {
		super();
		this.aData = aData;
	}
	
  //멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)
	
	public int getaData() {
		return aData;
	}
	public void setaData(int aData) {
		this.aData = aData;
	}
	@Override
	public String toString() {
		return "A [aData=" + aData + "]";
	}
	public void print() {
		System.out.println("A클래스 print함수");
	}
	
}
