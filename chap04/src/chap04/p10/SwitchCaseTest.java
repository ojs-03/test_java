package chap04.p10;

public class SwitchCaseTest {

	public static void main(String[] args) {
		// swich case : 정수, 문자, 문자열
		// swith(), 변수, 수식, 상수
		// switch 가능 : 정수형, 문자형(변수, 수식, 상수), 문자열
		// switch 불가능 : 실수형, 부울형
		// 1 => A학점, 2=>B학점, 3=>C학점, 4=>D학점 그외=>F학점
		
		String score = "4";
		switch (score) {
		case "1":
			System.out.printf("%s => A학점 \n",score);
			break;
		case "2":
			System.out.printf("%s => B학점 \n",score);
			break;
		case "3":
			System.out.printf("%s => C학점 \n",score);
			break;
		case "4":
			System.out.printf("%s => D학점 \n",score);
			break;

		default:
			System.out.printf("%s => F학점 \n",score);
			break;
		}
		System.out.println("The end");
	}

}
