package chap12.p28;

public interface A {
	//멤변(정적멤버상수:명시적초기값
	public static final int A_DATA = 10;
	
  //생성자 없음 (힙영역에 객체를 만들 수 없다)
	
	
  //멤버함수(정적추상함수, 디폴트메소드, 정적메소드)
	public abstract void abc();
	
	//다폴트메소드
	default void append(){
		System.out.printf("디폴트함수입니다.\n");
	}
	
	//정적메소드
	public static void staticAbc() {
		System.out.println("인터페이스에 정적메소드 함수입니다");
	}
	
}
