package chap10.p08;

public class MainTest {

	public static void main(String[] args) {
		// Human 객체를 생성하고, 출력한다
		Human human = new Human("홍길동", 40);
		human.setName("고길동");
		human.setAge(50);
		human.eat();
		human.sleep();
		System.out.printf("%s", human);

		// Student 객체생성 (부모 Human객체생성하고, 자식인 Studen객체생성)
		Student student = new Student(10, "굉길동", 30);
		System.out.printf("%s", student);
		student.setStudentId(20);
		student.setName("김길동");
		student.setAge(40);
		student.eat();
		student.sleep();
		System.out.printf("%s", student);

		// Worker 객체생성 (부모 Human객체생성하고, 자식인 Worker객체생성)
		Worker worker = new Worker(10, "기길동", 55);
		System.out.printf("\n %s", worker);
		worker.setWorkerId(100);
		worker.setName("웍길동");
		worker.setAge(50);
		worker.eat();
		worker.sleep();
		System.out.printf("\n %s", worker);
	}

}
