package chap14.p32;

// 점수가 100초과시 예외 발생하는 클래스
public class OverException extends Exception{
	public OverException() {
		this(null);
	}
	public OverException(String Message) {
		super(Message);
	}
	
}
