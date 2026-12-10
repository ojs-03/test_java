package chap10.p27;

public class B extends A {
	// 멤변(인멤,정멤)
	private int bData;

	// 생성자(디생,매생,this통합,부모생성자책임)
	public B() {
		this(0, 0);
	}

	public B(int bData, int aData) {
		super(aData);
		this.bData = bData;

	}

	// 멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)

	public int getbData() {
		return bData;
	}

	public void setbData(int bData) {
		this.bData = bData;
	}

	@Override
	public String toString() {
		String strData = String.format("aData = %d", this.getaData());
		return "B [bData=" + bData + "," + strData + "]";
	}
	@Override
	public void print() {
		System.out.println("B클래스 print함수");
	}
	
}
