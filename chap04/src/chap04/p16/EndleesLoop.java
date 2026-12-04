package chap04.p16;

public class EndleesLoop {

	public static void main(String[] args) {
		// 무한루프
		long count = 0;
		for (; ;) {
			if (count < 2000) {
				System.out.printf("%5d",count++);
			} else {
				break;
			}
		}

	}

}
