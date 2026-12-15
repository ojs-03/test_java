package chap14.p11;

public class MultiExceptionTest {

	public static void main(String[] args) {
		// 두가지 이상의 예외 발생을 처리
		
		try {
			System.out.println(3/1);
			int number = Integer.parseInt("20ds");
		} catch (ArithmeticException | NumberFormatException e) {
			System.out.println("숫자변경및 연산예외 발생");
		}  catch (Exception e) {
			System.out.printf("예외 처리 발생 %s /n",e.toString());
		} finally {
			System.out.println("프로그램 종료");
		}
		

	}

}
