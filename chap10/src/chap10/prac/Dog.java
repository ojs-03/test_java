package chap10.prac;

public class Dog extends Animal {

	// 멤버변수
	private String act;

	// 생성자
	public Dog() {
		this(null, null, 0);
	}

	public Dog(String act, String name, int age) {
		super(name, age);
		this.act = act;
	}

	// 멤버 함수
	public String getAct() {
		return act;
	}

	public void setAct(String act) {
		this.act = act;
	}

	@Override
	public String toString() {
		String strData = String.format("name= %s, age= %d", super.getName(), super.getAge());
		return "Dog [act=" + act + "," + strData + "]";
	}

}
