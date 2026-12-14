package chap13.p14;

public interface C {
//멤변(정적멤버상수:명시적초기값)
	public static final int sc = 10;
//생성자없음(힙영역 객체를 만들수 없다)
	
//멤함(추상메소드, 디폴트메소드, 정적메소드)
	public abstract void bcd();
}
