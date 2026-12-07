package chap06.p06;

public class ScoreTest {

	public static void main(String[] args) {
		// 학생의 인적사항, 성적 입력, 총점,평균,전체내용 출력
		// 1. 객체를 만든다
		Score score = new Score();
		
		//2. 멤버변수 값을 등록
		score.setName("ojs");
		score.setBan(8);
		score.setNo(10);
		score.setGender(false);
		score.setMath(100);
		score.setKor(100);
		score.setSci(90);
		
		
		//3. 총점 출력
		System.out.printf("총점 = %5d \n", score.total());
		//4. 평균을 출력한다
		System.out.printf("평균 = %.2f \n", score.average());
		//전체내용 출력
		System.out.printf("score = %s \n", score.toString());
		System.out.printf("score = %s \n", score);
	}

}
