package chap09.p15;

public class Student {

	//멤버변수: private
	//인스턴스멤버변수
	private String name;
	private int ban;
	private int kor;
	private int eng;
	private int math;
	
	
	//정적멤버변수
	public static String schoolname = "ㅇㅇ고";
	public static int count = 0;
	
	//생성자
	public Student() {
		this("고길동",4,100,100,100);
	}
	public Student(String name, int ban) {
		this(name,ban,100,100,100);
	}

	public Student(String name, int ban, int kor, int eng, int math) {
		super();
		Student.count++;
		this.name = name;
		this.ban = ban;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	//멤버함수
	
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
	
	public int total() {
		return kor + eng + math;
	}
	public double avr() {
		return total() / 3.0;
	}
	@Override
	public String toString() {
		String strData = String.format("total = %d, avr = %.2f", total(), avr() );
		return "Student [name=" + name + ", ban=" + ban + ", kor=" + kor + ", eng=" + eng + ", math=" + math + "," +strData+"]";
	}
	
	
	
}
