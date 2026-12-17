package exampleTest.chap02;

import java.util.Scanner;

// 국, 영, 수 입력받고 합계, 평균
// 과목점수 각각 40이상, 평균 60이상 합격, 아니면 불합격
public class Exam06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int kor = 0, eng = 0, math = 0;

		// 2. 무한반복
		while (true) {
			// 4. 패턴 검색
			try {
				// 1. 과목 점수입력
				System.out.print("국어 : ");
				kor = Integer.parseInt(scan.nextLine());
				System.out.print("영어: ");
				eng = Integer.parseInt(scan.nextLine());
				System.out.print("수학: ");
				math = Integer.parseInt(scan.nextLine());
			} catch (Exception e) {
				System.out.println("숫자패턴이 아닙니다.");
				continue;
			}
			// 3. 값 범위 체크
			if ((kor >= 0 && kor <= 100) && (eng >= 0 && eng <= 100) && (math >= 0 && math <= 100))
				break;
			System.out.println("과목에 대한 숫자범위 벗어남");
		}

		// 5. 연산 (합계, 평균, 합격유무)
		int total = kor + eng + math;
		double avr = total / 3.0;
		String isPass = (kor >= 40 && eng >= 40 && math >= 40 && avr >= 60.0) ? ("합격") : ("불합격");

		// 6. 출력
		System.out.printf("kor:%3d, eng:%3d, math:%3d, total:%4d, avreage:.2f, 합격상태:%s\n", kor, eng, math, total, avr,
		    isPass);
		// 7. 자원반납
		if (scan != null) {
			scan.close();
		}
		System.out.println("The end");

	}

}
