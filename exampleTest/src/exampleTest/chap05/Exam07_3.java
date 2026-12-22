package exampleTest.chap05;

import java.util.HashSet;
import java.util.Set;

public class Exam07_3 {

	public static void main(String[] args) {
		// 로또번호 당첨기

		Set<Integer> lottoSet = new HashSet<Integer>();

		while (true) {
			// 1. 랜덤 추출
			int num = (int) (Math.random() * (45 - 1 + 1) + 1);
			// 2. Set에 데이터추가(중복체크 필요없음)
			lottoSet.add(num);
			// 3. 등록된 사이즈가 6이면 종료
			if (lottoSet.size() == 6) {
				break;
			}
		}
		// 4. 번호 출력
		for (Integer integer : lottoSet) {
			System.out.printf("%-4d\n", integer);

		}
		// 5. 프로그램 종료
		System.out.println("프로그램종료");
	}

}
