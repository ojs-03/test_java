package chap07.p26;

public class Student {
	// 멤버변수
	String name;
	int ban;
	int no;
	String schoolName;
	boolean gender;

	// 디생, 매생, this 통합
	public Student() {
		this("홍길동", 1, 1, "고고고", true);

	}

	public Student(String name, int ban, int no) {
		this(name, ban, no, "고고고", true);
	}

	public Student(String name, int ban, int no, String schoolName, boolean gender) {
		super();
		this.name = name;
		this.ban = ban;
		this.no = no;
		this.schoolName = schoolName;
		this.gender = gender;
	}

	// 멤버함수(getter,setter)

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

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public boolean isGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	// 멤버함수(calculate, print)
	@Override
	public String toString() {
		return "Student [name=" + name + ", ban=" + ban + ", no=" + no + ", schoolName=" + schoolName + ", gender=" + gender
		    + "]";
	}

}
