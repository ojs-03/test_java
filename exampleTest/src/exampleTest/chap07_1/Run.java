package exampleTest.chap07_1;

import java.util.HashSet;
import java.util.Set;

public class Run {
	// 상수(커트라인:60)

	public static void main(String[] args) {
		// 학생 정보 출력

		// 1. 학생정보입력 Set으로 관리
		Set<Student> set = new HashSet<Student>();
		set.add(new Student("홍길동", "자바", 100, 1));
		set.add(new Student("홍길동", "자바", 50, 2));
		set.add(new Student("홍길동", "자바", 85, 3));
		set.add(new Student("홍길동", "자바", 60, 4));
		set.add(new Student("홍길동", "자바", 20, 5));
		// 2.학생 정보출력
		System.out.println("*************학생정보 출력*************");
		for (Student student : set) {
			student.inform();
		}
		
		
		// 3. 학생 성적출력
		int total = 0; 
		for (Student student : set) {
			total = total + student.getScore();
		}
		System.out.println("*************학생성적 출력*************");
		System.out.printf("학생 점수 합계 : %d\n", total);
		System.out.printf("학생 점수 평균 : %.1f\n", total/(double)(set.size()));
		// 4. 성적 결과 출력

		System.out.println("*************학생성적결과 출력*************");
		for (Student student : set) {
			if (student.getScore() >= 40) {
				System.out.printf("%s님 %d점으로 합격입니다\n",student.getName(),student.getScore());
			} else {
				System.out.printf("%s님 %d점으로 불합격입니다\n",student.getName(),student.getScore());
			}
		}
	}

}
