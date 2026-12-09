package chap10.p18.test;

public class B extends A {
	// 멤변(인멤,정멤)
	private int n;

	// 생성자(디생,매생,this통합,부모생성자책임)
	public B() {
		this(10, 10);
	}

	public B(int n, int m) {
		super();
		this.n = n;
		this.setM(0);
	}

	// 멤함(인멤함,정멤함,오버로딩,연산,출력,getter,setter)

	public int getN() {
		return n;
	}

	public void setN(int n) {
		this.n = n;
	}

	public void dfg() {
		System.out.println("B클래스의 dfg()함수 출력");
	}

	@Override
	public String toString() {
		String strData = String.format("m = %d", this.getM());
		return "B [n=" + n + "," + strData + "]";
	}

}
