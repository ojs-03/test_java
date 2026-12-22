package exampleTest.chap05;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("값을 입력 : ");
		int num = Integer.parseInt(scan.nextLine());
		System.out.printf("양의정수 : %d\n", num);
		int[] intArray = new int[num];
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("%3d", i + 1);
		}
		if (scan != null) {
			scan.close();
		}
	}

}
