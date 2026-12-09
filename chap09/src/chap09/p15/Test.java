package chap09.p15;

public class Test {

	public static void main(String[] args) {
		// 객체 3개 생성
		Student student1 = new Student("고길동",3, 100, 100, 100);
		Student student2 = new Student("홍길동",3, 100, 100, 100);
		Student student3 = new Student("김길동",3, 100, 100, 100);

		System.out.printf("%s \n", student1);
		System.out.printf("%s \n", student2);
		System.out.printf("%s \n", student3);
		System.out.printf("%d \n", Student.count);
		System.out.printf("%s \n", Student.schoolname);
	}

}
