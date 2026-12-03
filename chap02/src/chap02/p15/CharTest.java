package chap02.p15;

public class CharTest {

	public static void main(String[] args) {
		// 전세계 모든 문자를 저장하는 방식 (유니코드) 숫자 0 ~ 2^16-1 (대략65355)
		// 값으로 저장, 10진수로 저장, 16진수저장 , 유니코드 저장
		char charData = 'A';
		charData = 65;
		charData = 0x41;
		charData = '\u0041';
		
		System.out.printf("charData = %c \n",charData);

	}

}
