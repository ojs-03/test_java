package exampleTest.chap07_2.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chap07_2.controller.StudentContoller;
import exampleTest.chap07_2.model.Student;

public class StudentView {
	// 인벱
	private StudentContoller sc;
	private Scanner scan;
	// 디생,매생,통합
	public StudentView() {
		sc = new StudentContoller();
		scan = new Scanner(System.in);
	}

	public StudentView(StudentContoller sc) {
		super();
		this.sc = sc;
	}

	// get,set
	public StudentContoller getSc() {
		return sc;
	}

	public void setSc(StudentContoller sc) {
		this.sc = sc;
	}

	// 화면출력

	public void studentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.학생 정보 출력, 2.학생 성적 출력, 3.성적 결과 출력 4.학생 정보 로드 5.학생정보검색 6.종료\n");
			System.out.print(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1.학생 정보 출력\n");
				studentInfoPrint();
				break;
			case 2:
				System.out.printf("2.학생 성적 출력\n");
				studentScorePrint();
				break;
			case 3:
				System.out.printf("3.성적 결과 출력\n");
				studentPassPrint();
				break;
			case 4:
				System.out.printf("4.학생 정보 로드\n");
				sc.studentLoad();
				break;
			case 5:
				System.out.printf("5.학생 정보 검색\n");
				studentFind();
				break;
			case 6:
				System.out.printf("5.종료\n");
				exitFlag = true;
				break;
			default:
				// 잘못된 입력
				System.out.printf("잘못된 입력\n");
				break;
			}
		}

	}

	// 1. 학생정보출력
	public void studentInfoPrint() {
		List<Student> ls = sc.getLs();
		for (Student student : ls) {
			System.out.printf("%s", student);
		}
	}

	// 2. 성적출력(총점,평균)
	public void studentScorePrint() {
		double[] totalAvr = sc.studentScorePrint();
		System.out.printf("학생성적 총점: %d점\n", (int) totalAvr[0]);
		System.out.printf("학생성적 평균: %.2f점 \n", totalAvr[1]);
	}

	// 3. 합격유무출력
	public void studentPassPrint() {
		String[] passArr = sc.studentPassPrint();
		for (String string : passArr) {
			System.out.printf("%s\n", string);
		}
	}

	// 4.학생정보로드
	public void studentLoad() {
		sc.studentLoad();
	}

	// 5. 학생정보검색
	public void studentFind() {
		System.out.print("검색할 학생이름 ->");
		String name = scan.nextLine();
		List<Student> findStudent = sc.studentFind(name);
		if (findStudent.size()<=0) {
			System.out.printf("%s님은 찾을수 없음",name);
			return;
		}
		for (Student student : findStudent) {
			System.out.printf("%s\n",student);
		}
	}
}
