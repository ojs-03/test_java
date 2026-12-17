package exampleTest.chap02;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// 값 입력받기
		Scanner scan = new Scanner(System.in);

		System.out.print("이름 : ");
		String name = scan.nextLine();
		System.out.print("학년 : ");
		String age = scan.nextLine();
		System.out.print("반 : ");
		String classnum = scan.nextLine();
		System.out.print("번호 : ");
		String num = scan.nextLine();
		System.out.print("성별(M/F) : ");
		String gender = scan.nextLine();
		System.out.print("성적(소수점둘째까지) : ");
		String score = scan.nextLine();

		// 값 형변환

		try {
			int ageI = Integer.parseInt(age);
			int classnumI = Integer.parseInt(classnum);
			int numI = Integer.parseInt(num);
			double scoreD = Double.parseDouble(score);
			char gender_ = gender.toUpperCase().charAt(0);
			String strGender;
			
			if (gender_ == 'M') {
				strGender = "남자";
			} else {
				strGender = "여자";
			}
			System.out.printf(" 이름: %s\n", name);
			System.out.printf(" 학년: %d\n", ageI);
			System.out.printf(" 반: %d\n", classnumI);
			System.out.printf(" 번호: %d\n", numI);
			System.out.printf(" 성별: %s\n", gender);
			System.out.printf(" 성적: %.2f\n", scoreD);
			System.out.printf("%d학년 %d반 %d번 %s %s의 성적은 %.2f.이다.\n",ageI,classnumI,numI,name,strGender,scoreD);
			
			
		} catch (NumberFormatException e) {
			System.out.println("정확한 데이터값을 입력하지 않음");
		} catch (Exception e) {
			System.out.println("예외 발생했음");
			System.out.printf("%s",e.toString());
		}
		if (scan != null) {
			scan.close();
		}
		System.out.println("The end");


	}

}
