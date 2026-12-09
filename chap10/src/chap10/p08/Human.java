package chap10.p08;

public class Human {
	//멤버변수(인스턴스, 정적)
	private String name;
	private int age;
	
	//생성자(디폴드생성자, 매개생성자, 오버로딩-this통합)
	public Human() {
	  this(null, 0);
	}

	public Human(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	
	//멤버함수(인스턴스,정적: getter, setter, cal, print)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void eat() {
		System.out.printf("\n%s씨가 먹습니다.",name);
	}
	public void sleep() {
		System.out.printf(" \n%s씨가 잡니다. \n",name );
	}
	
	@Override
	public String toString() {
		return " \nHuman [name=" + name + ", age=" + age + "] \n";
	}
	
	
}
