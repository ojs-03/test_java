package chap10.p59;

import java.util.Objects;

public class A {
	// 멤변(인멤,정멤)
	private int no;
	private int score;
	private String name;
	// 생성자(디생,매생,this통합,부모생성자책임)

	public A() {
		this(0, 0, null);
	}

	public A(int no, int score, String name) {
		super();
		this.no = no;
		this.score = score;
		this.name = name;
	}

	// 멤함(인멤함,정멤함,오버로딩,연산,겟터,셋터,
	// (오버라이딩)equals,hashcode,toString)

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	@Override
	public String toString() {
		return "A [no=" + no + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if ((obj instanceof A) == false) {
			return false;
		}
		// 다운캐스팅
		A a = (A) obj;
		return this.no == a.no && this.score == a.score && this.name.equals(a.name);
	}

	@Override
	public int hashCode() {
		return Objects.hash(no,score,name);
	}

}
