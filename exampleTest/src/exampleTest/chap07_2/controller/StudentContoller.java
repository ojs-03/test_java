package exampleTest.chap07_2.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chap07_2.model.Student;

// view로부터 요청 -> 데이터(model)를 가져와서 연산 -> view제공
public class StudentContoller {
	// 인멤
	public static final int CUT_LINE = 60;
	private List<Student> ls;

	// 디생, 매생, 통합
	public StudentContoller() {
		this.ls = new ArrayList<Student>();
	}

	// 겟터,셋터

	public List<Student> getLs() {
		return ls;
	}

	// 멤버정보로드함수
	public void studentLoad() {
		ls.clear();
		ls.add(new Student("김길동", "자바", 100, 1));
		ls.add(new Student("이길동", "자바", 85, 2));
		ls.add(new Student("리길동", "자바", 60, 3));
		ls.add(new Student("히길동", "자바", 80, 4));
		ls.add(new Student("미길동", "자바", 50, 5));

	}

	// 학생 성적계산(총점, 평균)
	public double[] studentScorePrint() {
		double[] totalAvr = new double[2];
		double total = 0.0;
		for (Student s : ls) {
			total = total + s.getScore();
		}
		double avr = total / ls.size();
		totalAvr[0] = total;
		totalAvr[1] = avr;
		return totalAvr;
	}

	// 학생합격상태
	public String[] studentPassPrint() {
		String[] passArr = new String[ls.size()];
		int i = 0;
		for (Student s : ls) {
			if (s.getScore() >= CUT_LINE) {
				passArr[i] = String.format("%s님 합격", s.getName());
			} else {
				passArr[i] = String.format("%s님 불합격", s.getName());

			}
			i++;
		}
		return passArr;
	}
	// 학생 정보 검색

	public List<Student> studentFind(String name) {
		List<Student> findStudent = new ArrayList<Student>();
		for (Student student : ls) {
			if (student.getName().equals(name)) {
				findStudent.add(student);
			}
		}
		return findStudent;
	}

}
