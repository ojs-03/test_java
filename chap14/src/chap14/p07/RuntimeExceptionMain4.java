package chap14.p07;


public class RuntimeExceptionMain4 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일 할대 에러가 발생 안함
		// 실행할때 예외가 발생

		String data = "10@";
		try {
			int num = Integer.parseInt(data);
			System.out.printf("data = %s , num = %d \n", data, num);
			System.out.println("정상");
		} catch (NumberFormatException e) {
			System.out.printf("형변환 예외 발생 data = %s \n예외발생내용 : %s \n", data, e.toString());
		} catch (Exception e) {
			System.out.printf("예외 발생: %s \n",e.toString());
		}

		System.out.println("The end");
	}

}
