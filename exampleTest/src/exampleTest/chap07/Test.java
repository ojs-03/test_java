package exampleTest.chap07;

import java.util.Objects;

public class Test implements Comparable<Test>{
	private String name;
	private int age;
	private String id;

	public Test() {
		this(null, 0, null);
	}

	public Test(String name, int age, String id) {
		super();
		this.name = name;
		this.age = age;
		this.id = id;
	}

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

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.id);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Test)) {
			return false;
		}
		Test t = (Test)obj;
		return this.id.equals(t.id);
	}

	@Override
	public String toString() {
		return " [" + name + ", " + age + ", " + id + "]";
	}

	public void inform() {
		System.out.println(this.toString());
	}
	
	@Override
	public int compareTo(Test t) {
		this.id.equals(t.id);
		return 0;
	}
}
