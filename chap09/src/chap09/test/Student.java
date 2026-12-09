package chap09.test;

public class Student {
// 인스턴스멤버변수, 정적멤버변수
	private String name;
	private int ban;
	private int no;
	private int math;
	private int eng;
	private int kor;

	public static String schoolname;
	public static int count;

// 생성자 this	
	public Student() {
		this("홍길동", 3, 10, 100, 100, 100);
	}

	public Student(String name, int ban, int no, int math, int eng, int kor) {
		super();
		Student.count++;
		this.name = name;
		this.ban = ban;
		this.no = no;
		this.math = math;
		this.eng = eng;
		this.kor = kor;
	}

// 멤버함수(get,set,계산,출력)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBan() {
		return ban;
	}

	public void setBan(int ban) {
		this.ban = ban;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int total() {
		return math + kor + eng;
	}

	public double avr() {
		return (math + kor + eng) / 3;
	}

	@Override
	public String toString() {
		String strData = String.format("총점 = %d, 평균 = %.2f", total(), avr());
		return "Student [name=" + name + ", ban=" + ban + ", no=" + no + ", math=" + math + ", eng=" + eng + ", kor="
				+ kor + "," + strData + "]";
	}

}
