package chap09.p14;

public class StaticTest {

	public static void main(String[] args) {
		
		System.out.println(Student.getSchoolName());
    for (int i = 0; i < Student.scoreArray.length; i++) {
        System.out.printf("scoreArray[%d] = %d \n", i, Student.scoreArray[i]);
    }
		
		Student student = new Student();
		
		System.out.println(Student.schoolName);
		System.out.println(Student.studentObjectCount);
		

		
		// Student 객체 3개 만든다
		Student student1 = new Student("길동",100,100,100);
		Student student2 = new Student("개동",90,90,90);
		Student student3 = new Student("신동",80,80,80);
		
		// 정적멤버변수에 공통인 학교이름을 부여한다
		Student.schoolName = "인성고";
		
		//출력
		System.out.printf("%s \n , ",student1);
		System.out.printf("%s \n , ",student2);
		System.out.printf("%s \n , ",student3);
		
		//현재 Student 객체 카운트
		System.out.printf("Student 객체수 %d \n , ",Student.studentObjectCount);
		
		
		System.out.println("The end");
		
	}

}
