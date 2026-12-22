package chap16.p19;

public class D<T extends B> {
	private T t;

	public D() {
		t = null;
	}

	public T getT() {
		return t;
	}

	public void setT(T t) {
		this.t = t;
	}

}
