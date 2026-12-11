package chap12.p15;

public interface B {
	// 멤변(정적멤버상수:명시적초기값, (public static final) -> 인터페이스에서는 앞에 자동으로 붙는다.
	int B_DATA = 20;

	// 생성자 없음 (힙영역에 객체를 만들 수 없다)

	// 멤버함수(정적추상함수)(public abstract)->이것도 마찬가지
	void bcd();
}
