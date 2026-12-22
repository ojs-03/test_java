package exampleTest.chap05;

public class Exam10 {

	public static void main(String[] args) {
		// 주사위 5번 굴리기 기록 프로그램
		int[] dice = new int[5];
		int max = 0;

		for (int i = 0; i < dice.length; i++) {
			int num = (int) (Math.random() * 6) + 1;
			dice[i] = num;
		}
		System.out.print("주사위 결과 : ");
		for (int j = 0; j < dice.length; j++) {
			if (dice[j] > max) {
				max = dice[j];
			}

			System.out.printf("%5d", dice[j]);
		}
		System.out.println();
		System.out.printf("주사위 최댓값 : %d", max);

	}

}
