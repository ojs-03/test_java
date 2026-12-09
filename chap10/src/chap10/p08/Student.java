package chap10.p08;

//부모:Human
public class Student extends Human {

	// 멤버변수(인스턴스, 정적)
	private int studentId;

	// 생성자(디폴드생성자, 매개생성자, 오버로딩-this통합) , 부모
	// 자식은 반드시 부모생성자를 책임진다(부모매개변수가 많은것)
	public Student() {
		this(0, null, 0);
	}

	public Student(int studentId, String name, int age) {
		super(name, age);
		this.studentId = studentId;
	}

	// 멤버함수(인스턴스,정적: getter, setter, cal, print)

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	@Override
	public String toString() {
		String strData = String.format("name %s, age = %d", super.getName(), this.getAge());
		return "Student [studentId=" + studentId + "," + strData + "]";
	}

}
