package exampleTest.chap10.model;

import java.util.Objects;

public class Student implements Comparable<Student> {
	// 멤버함수
	private String name;
	private int id;
	private int kor;
	private int eng;
	private int math;
	private int total;
	private double avg;

	// 생성자
	public Student() {
		this(null, 0, 0, 0, 0);
	}

	public Student(String name, int id, int kor, int eng, int math) {
		super();
		this.name = name;
		this.id = id;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		this.total = kor + eng + math;
		this.avg = this.total/3.0;
	}

	// 멤버함수

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public double getAvg() {
		return avg;
	}

	public void setAvg(double avg) {
		this.avg = avg;
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student s = (Student) obj;
		return this.id == s.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.id);
	}

	@Override
	public int compareTo(Student s) {
		return this.id - s.id;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", kor=" + kor + ", eng=" + eng + ", math=" + math + ", total="
		    + total + ", avg=" + avg + "]";
	}

}
