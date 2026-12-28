package exampleTest.chap10.view;

import java.util.Scanner;

import exampleTest.chap10.controller.StudentController;


public class SudentViewer {

	// 멤함
	private StudentController sc;
	private Scanner scan;

	public SudentViewer() {
		sc = new StudentController();
		scan = new Scanner(System.in);
	}

	public void StudentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.학생정보추가\n2.전체학생목록\n3.학생검색\n4.학생삭제\n5.학생정보수정\n6.총점내림차순 및 석차부여\n7.종료\n->");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				// 1.학생정보추가
				addStudent();
				break;
			case 2:
				// 2.전체학생목록
				break;
			case 3:
				// 3.학생검색
				break;
			case 4:
				// 4.학생삭제
				break;
			case 5:
				// 5.정보수정
				break;
			case 6:
				// 6.총점 내림차순, 석차부여
				break;
			case 7:
				if (scan != null) {
					scan.close();
				}
				exitFlag = true;
				break;

			default:
				System.out.println("올바른번호입력");
				break;
			}
		}
		
	}
	
	
	//1.학생정보추가
	private void addStudent() {
		System.out.println("이름:");
		String name = scan.nextLine();
		System.out.println("번호:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("국어:");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.println("영어:");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.println("수학:");
		int math = Integer.parseInt(scan.nextLine());
		String message = sc.addStudent(name, id, kor, math, eng);
		System.out.println(message);
	}

}
