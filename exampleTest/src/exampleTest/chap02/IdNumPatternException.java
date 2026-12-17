package exampleTest.chap02;

public class IdNumPatternException extends Exception{
	
	public IdNumPatternException() {
		this("주민번호 예외 발생");
	}

	public IdNumPatternException(String message) {
		super(message);
	}
	
}
