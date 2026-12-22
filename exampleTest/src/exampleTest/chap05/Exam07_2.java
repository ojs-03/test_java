package exampleTest.chap05;

public class Exam07_2 {

	public static void main(String[] args) {
		// 1. 입력 객채(Scanner)
		// 2. 반복문 6번 반복(로또번호 6번 반복해서 배열저장)
		// 2.1 랜덤을 통해서 로또번호 선택값이 타당하지 않았을때 타당할때까지 무한루프
		int[] lottoArray = new int[6];
		int num = 0;

		for (int i = 0; i < lottoArray.length; i++) {
			// 뽑는 번호 타당한지 체크, 아니라면 될때까지 반복
			while (true) {
				num = (int) (Math.random() * (45 - 1 + 1) + 1);
				// 배열속 중복값 있는지 체크
				boolean flag = false;
				for (int j = 0; j < lottoArray.length; j++) {
					if (num == lottoArray[j]) {
						flag = true;
						break;
					}
				}
				if (flag == true) {
					continue;
				} else {
					break;
				}
			}

			lottoArray[i] = num;

		} // eo for
		for (int i = 0; i < lottoArray.length; i++) {
			System.out.printf("%-4d", lottoArray[i]);
		}
	}

}
