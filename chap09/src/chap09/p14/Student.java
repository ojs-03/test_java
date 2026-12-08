package chap09.p14;

public class Student {
	// 멤버변수(인변, 정변): private
	// 인스턴드멤버변수
	private String name;
	private int kor;
	private int eng;
	private int math;
	// 정적멤버변수(Student 모든객체가 공통으로 사용)
	public static String schoolName;
	public static int studentObjectCount = 0;

	// 생성자(디생,매생,this통합) : class
	public Student() {
		this(null, 0, 0, 0);
	}

	public Student(String name, int kot, int eng, int math) {
		super();
		//객체가 만들어질 때 마다 객체 카운트를 증가시킨다
		Student.studentObjectCount++;
		
		this.name = name;
		this.kor = kot;
		this.eng = eng;
		this.math = math;
	}

	// 멤버함수(getter, setter, calculate, print): public, overloading(함수명 같고,
	// 매개변수갯수다르고,갯수같으면다른타입)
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

	public static String getSchoolName() {
		return schoolName;
	}

	public static void setSchoolName(String schoolName) {
		Student.schoolName = schoolName;
	}

	public int total() {
		return this.eng + this.kor + this.math;
	}

	public double average() {
		return total() / 3.0;
	}

	@Override
	public String toString() {
		String strData = String.format("total = %d, avr = %.2f, 학교명: %s", total(), average(), Student.schoolName);
		return "[name=" + name + ", kor=" + kor + ", eng=" + eng + ", math=" + math + "," + strData + "]";
	}

}
