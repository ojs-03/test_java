package exampleTest.chap02;

import java.util.Scanner;

public class Exam06copy {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("국어: ");
		String data1 = scan.nextLine();
		System.out.println("영어: ");
		String data2 = scan.nextLine();
		System.out.println("수학: ");
		String data3 = scan.nextLine();
		
		try {
			int kor = Integer.parseInt(data1);
			int eng = Integer.parseInt(data2);
			int math = Integer.parseInt(data3);
			int total = kor + eng + math;
			int avr = total / 3;
			
			if (kor >= 40 && eng >= 40 && math >= 40 && avr >= 60) {
				System.out.printf("국어 : %d\n",kor);
				System.out.printf("국어 : %d\n",eng);
				System.out.printf("국어 : %d\n",math);
				System.out.printf("합계 : %d\n",total);
				System.out.printf("평균 : %d\n",avr);
				System.out.println("합격");
				
			}else {
				System.out.printf("국어 : %d\n",kor);
				System.out.printf("국어 : %d\n",eng);
				System.out.printf("국어 : %d\n",math);
				System.out.printf("합계 : %d\n",total);
				System.out.printf("평균 : %d\n",avr);
				System.out.println("불합격");
			}
		} catch (NumberFormatException e) {
			System.out.println("넘버 포맷 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외 발생 : %s\n\n",e.toString());
		} finally {
			if (scan != null) {
				scan.close();
			}
		}
		
		
		
		
		
		
		
		
		
		
	}

}
