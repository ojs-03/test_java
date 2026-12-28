package exampleTest.chap10.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chap10.model.Student;

public class StudentController {

	//멤변
	private List<Student> ls;
	
	//생성자
	public StudentController() {
		this.ls = new ArrayList<Student>();
	}
	//멤함

	public List<Student> getLs() {
		return ls;
	}
	
	public String addStudent(String name, int id, int kor, int math, int eng) {
		if (id <= 0 || kor < 0 || kor > 100 || math < 0 || math > 100 || eng < 0 || eng > 100) {
			return "번호와 성적을 올바르게 입력";
		}
		Student student = new Student(name, id, kor, eng, math);
		
		for (Student student_ : ls) {
			if (student_.getId() == id) {
				return "다른 번호를 입력해주세요";
			}
		}
		ls.add(student);
		return "입력성공";
	}
	
	
}
