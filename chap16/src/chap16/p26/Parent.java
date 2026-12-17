package chap16.p26;
//제네릭 클래스
public class Parent<T> {
	private T t;

	public Parent() {
		t = null;
	}

	public T getT() {
		return t;
	}

	public void setT(T t) {
		this.t = t;
	}

}
