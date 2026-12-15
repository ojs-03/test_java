package chap14.p27;

public class MyRuntimeException extends RuntimeException {
	private String message;

	public MyRuntimeException() {
		this(null);
	}

	public MyRuntimeException(String message) {
		super(message);
		this.message = message;
	}

}
