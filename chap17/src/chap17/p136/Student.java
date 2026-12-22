package chap17.p136;

import java.util.Objects;

public class Student implements Comparable<Student> {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int no;
	private String name;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Student(int no, String name) {
		super();
		this.no = no;
		this.name = name;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.no);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student student = (Student) obj;
		return this.no == student.no;
	}

	@Override
	public String toString() {
		return "[" + no + "," + name + "]";
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
	// 1) 정렬을 할려면 해당 클래스에 implements Comparable<Student> 구현
	// 2) 구현하고 반드시 compareTo 오버라이딩해야한다
	// 3) 비교하고자 할 멤버변수가 값 같을경우 0 리턴, 클경우 1이상, 작을경우 -1이하
	@Override
	public int compareTo(Student student) {
		return this.no - student.no;

	}
}
