package exampleTest.chap05;

import java.util.Iterator;

public class Exam07 {

	public static void main(String[] args) {
		// 1. 로또배열선언(사이즈:6)
		int num = 0;

		int[] lotto = new int[6];
		for (int i = 0; i < lotto.length; i++) {

			// 5. 무한반복
			while (true) {

				// 2. 랜덤값을 발생시켜서 저장 (1~45)
				num = (int) (Math.random() * (45 - 1 + 1) + 1);

				// 3. 중복 확인
				boolean findflag = false;
				for (int j = 0; j < lotto.length; j++) {
					if (num == lotto[j]) {
						findflag = true;
						break;
					}
				}

				// 4. 중복이 발생되면 다시 랜덤값을 추출
				if (findflag == false) {
					break;
				}
			}
			// 6. 해당되는 배열에 저장
			lotto[i] = num;
		}
		//7. 로또번호 출력
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%5d",lotto[i]);
		}
		
	}
	

}
