package exampleTest.chap05;

public class Exam07_1 {

	public static void main(String[] args) {
		// 1. 입력 객채(Scanner)

		// 2. 반복문 6번 반복(로또번호 6번 반복해서 배열저장)
		// 2.1 랜덤을 통해서 로또번호 선택값이 타당하지 않았을때 타당할때까지 무한루프
		int[] lottoArray = new int[6];
		int number = 0;
		
		for (int i = 0; i < 6; i++) {
			// 뽑는번호 타당한지 체크, 아니라면 될때까지 반복
			while (true) {
				number = (int) (Math.random() * (45 - 1 + 1) + 1);
				// 배열속에서 중복값이 있는지 체크
				boolean findFlag = false;
				for (int j = 0; j < lottoArray.length; j++) {
					if (number == lottoArray[j]) {
						findFlag = true;
						break;
					}
				}
				if(findFlag == false) {
					break;
				}
			}
			lottoArray[i] = number;
		}
		for (int i = 0; i < lottoArray.length; i++) {
			System.out.printf("%-4d",lottoArray[i]);
			
		}
		System.out.println("The end");
	}
	
}
