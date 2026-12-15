package chap14.p32;

public class A {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int score;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public A() {
		this(0);
	}

	public A(int score) {
		super();
		this.score = score;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "A [score=" + score + "]";
	}

	// 점수가 음수가 들어오면 예외처리 발생(MinusExcep)
	// 점수가 100초과 들어오면 예외처리 발생(OverExcep)
	public void checkScore() throws MinusException, OverException {

		if (this.score < 0) {
			throw new MinusException("예외음수값입력");
		} else if (this.score > 100) {
			throw new OverException("예외: 100초과");
		} else {
			System.out.println("정상값입니다.");

		}
		// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
		// 이너인터페이스(정적 이너인터페이스)
	}
}