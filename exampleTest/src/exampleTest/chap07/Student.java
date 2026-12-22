package exampleTest.chap07;

import java.util.Objects;

public class Student implements Comparable<Student> {
	// 인멤
	private int no;
	private String name;
	private String subject;
	private int score;

	// 디생,매생,this통합,부모책임]
	public Student() {
		this(0, null, null, 0);
	}

	public Student(int no, String name, String subject, int score) {
		super();
		this.no = no;
		this.name = name;
		this.subject = subject;
		this.score = score;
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

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		 return String.format("번호:%d /이름: %s / 과목: %s / 점수: %d\n", no, name, subject, score);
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
		Student s = (Student) obj;
		return this.no == s.no;
	}

	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		return this.no - s.no;
	}

	public String inform() {
		return this.toString();
	}
}
