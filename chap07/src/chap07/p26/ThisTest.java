package chap07.p26;

public class ThisTest {

	public static void main(String[] args) {
		// student 객체를 만들어서 출력해보는 기능구현
		Student student = new Student();
		Student student2 = new Student("김길동", 2, 10);
		Student student3 = new Student("고길동", 3, 11, "구구고", false);
		
		
		// 출력
		System.out.println(student);
		System.out.println(student2);
		System.out.println(student3);
		
	}

}
