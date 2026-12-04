package chap04.p15;

public class ForTest {

	public static void main(String[] args) {
		// 반복문 1~10까지 출력
		for (int i = 0; i < 10 + 1; i++) {
			System.out.printf("%-5d" ,i);
		}
		
		// 0~8 까지 짝수만 출력 (복합대입연산자 += 사용)
		for (int i = 0; i < 8+1; i+=2) {
			System.out.printf("%-5d" , i);
		}
		
		// 10 ~ 1 
		for (int i = 10; i > 1-1; i-- ) {
			System.out.printf("%-5d", i);
		}
		
		// 99~0 까지 3씩 감소
		for (int i = 99; i > 1-1; i-=3 ) {
			System.out.printf("%-5d", i);
		}
	}
}
