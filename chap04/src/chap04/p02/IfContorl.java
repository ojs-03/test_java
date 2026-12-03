package chap04.p02;

public class IfContorl {

	public static void main(String[] args) {
		// 제어문 3가지중에 if(){} 방식
		// print format 출력양식 : 정수형: (%d,%x,%o) 실수형: (%f)
		// 부울형: (%b) 문자형:(%c) 문자열(%s)
		if (3 > 5) {
			System.out.printf("%s \n", "안녕");
			System.out.printf("%s \n", "방가");
		}
		System.out.printf("%s \n", "the end");

	}

}
