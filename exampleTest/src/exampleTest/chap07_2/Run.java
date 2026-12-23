package exampleTest.chap07_2;

import java.util.HashSet;
import java.util.Set;

import exampleTest.chap07_2.model.Student;
import exampleTest.chap07_2.view.StudentView;

public class Run {
	public static void main(String[] args) {
		//화면객체 생성 실행
		StudentView sv = new StudentView();
		sv.studentMenu();
		System.out.println("프로그램이 종료");
	}
}