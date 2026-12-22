package chap16.p19;

public class GenericBoundMain {

	public static void main(String[] args) {
		D<B> d1 = new D();
		// d1.setT(new Object());
		// d1.setT(new A());
		d1.setT(new B());
		d1.setT(new C());

	}

}
