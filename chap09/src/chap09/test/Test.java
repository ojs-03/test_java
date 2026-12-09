package chap09.test;

public class Test {

	public static void main(String[] args) {
		Student student1 = new Student("김길동", 1, 10, 100, 100, 100);
		Student student2 = new Student("이길동", 1, 10, 100, 100, 100);
		Student student3 = new Student("박길동", 1, 10, 100, 100, 100);
		Student.schoolname = "기기고";
		
		System.out.println(student1);
		System.out.println(student2);
		System.out.println(student3);
		System.out.printf("%s \n",Student.schoolname);
		System.out.printf("%d \n",Student.count);
	}

}
