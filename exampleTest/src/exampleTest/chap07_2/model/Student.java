package exampleTest.chap07_2.model;

import java.util.Objects;

public class Student implements Comparable<Student> {

	private String name;
	private String subject;
	private int score;
	private int no;

	public Student() {
		this(null, null, 0, 0);
	}

	public Student(String name, String subject, int score, int no) {
		super();
		this.name = name;
		this.subject = subject;
		this.score = score;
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

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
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

	@Override
	public String toString() {
		return String.format("번호:%d /이름: %s / 과목: %s / 점수: %d\n", no, name, subject, score);
	}

	public void inform() {
		System.out.println(this.toString());
	}

}
