package exampleTest.chap11.model;

import java.util.Objects;

public class Student implements Comparable<Student> {
	// 인멤
	public static final int SUBJECT_COUNT = 3;
	private int id;
	private String name;
	private int kor;
	private int eng;
	private int math;
	private int total;
	private double avg;
	private int rank;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	
	public Student(int id, String name) {
		this(id, name, 0, 0, 0);
	}
	
	public Student(int id, String name, int kor, int eng, int math) {
		super();
		this.id = id;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		this.total = kor + eng + math;
		this.avg = (double) this.total / SUBJECT_COUNT;
	}

	

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	// hashCode, equals : 두개의 객체가 같은지 비교
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student s = (Student) obj;
		return this.id == s.id;
	}

	// 정렬: 음수, 0, 양수
	@Override
	public int compareTo(Student s) {
		return this.id - s.id;
	}

	@Override
	public String toString() {
		String avgFormat = String.format("%.2f", this.avg);
		return "[" + id + ", " + name + ", " + kor + ", " + eng + ", " + math + ", " + total + ", " + avgFormat + ", "
		    + rank + "]";
	}

}
