package chap13.p04;

public class InnerTest {

	public static void main(String[] args) {
		// A 클래스안에 InnerA클래스(인스턴스멤버클래스)를 생성
		// 1. outer class 객체생성
		// 2. inner class 객체생성 (a객체를 이용해서)
		// A.InnerA innera = a.new InnerA();
		A a = new A(10);
		System.out.printf("a.toString() = %s \n", a.toString());

//		InnerA innera = new InnerA();
		A.InnerA innera = a.new InnerA();
		innera.bcd();

	}

}
