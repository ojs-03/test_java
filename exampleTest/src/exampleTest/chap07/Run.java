package exampleTest.chap07;

import java.util.HashSet;
import java.util.Set;

public class Run {
	// 상수(커트라인:60)
	public static final int CUT_LINE;
	static {
		CUT_LINE = 60;
	}

	public static void main(String[] args) {
		// 학생 정보 출력

		// 1. 학생정보입력 Set으로 관리
		Set<Student> set = new HashSet<Student>();
		set.add(new Student(1, "김길동", "자바", 100));
		set.add(new Student(2, "박길동", "디비", 50));
		set.add(new Student(3, "이길동", "화면", 85));
		set.add(new Student(4, "정길동", "서버", 60));
		set.add(new Student(5, "홍길동", "자바", 20));

		// 2.학생 정보출력
		System.out.println("***********학생정보 출력***********");
		for (Student student : set) {
			System.out.printf("%s", student);
		}

		// 3. 학생 성적출력
		int total = 0;
		for (Student student : set) {
			total = total + student.getScore();
		}
		System.out.println("***********학생성적 출력***********");
		System.out.printf("학생 점수 합계: %d\n", total);
		System.out.printf("학생 평균: %.1f\n", total / (double) (set.size()));

		// 4. 성적 결과 출력
		System.out.println("***********성적결과 출력***********");
		for (Student student : set) {
			if (student.getScore() >= Run.CUT_LINE) {
				System.out.printf("%s학생은 통과입니다.\n", student.getName());
			} else {
				System.out.printf("%s학생은 재시험입니다.\n", student.getName());
			}

		}

	}

}
