package exampleTest.chap05;

public class Exam06 {
	// 10개의 값을 저장할수있는 정수형배열을 선언 및 할당하고
	// 1~10 사이의 난수를 발생시켜 배열에 초기화 후
	// 배열전체값과 그값중에서 최대값과 최소값을 출력하세요
	public static void main(String[] args) {
		// 1. 10개 정수형 배열생성
		int[] array = new int[10];

		// 2. 1~10 사이의 난수 저장
		for (int i = 0; i < array.length; i++) {
			array[i] = (int) (Math.random() * (10 - 1 + 1) + 1);
		}

		// 3.배열전체값 출력
		for (int i = 0; i < array.length; i++) {
			System.out.printf("%4d", array[i]);
		}

		// 4. 최대값
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}
		System.out.printf("최대값 : %4d\n",max);
	}

}
