package chap14.p32;

//값이 음수면 예외를 발생 시키는 클래스(checked Exception)
public class MinusException extends Exception{
	
	public MinusException() {
		this(null);
	}
	public MinusException(String message) {
		super(message);
	}
	
}
