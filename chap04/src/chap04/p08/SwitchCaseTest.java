package chap04.p08;

public class SwitchCaseTest {

	public static void main(String[] args) {
		// swich case문을 if(){} else if(){} else if(){}
		
		String score = "1";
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
		System.out.printf("%s \n","*".repeat(50));
		
		
		if (score.equals("1") == true) {
			System.out.printf("%s => A학점 \n",score);
		} else if (score.equals("2") == true) {
			System.out.printf("%s => B학점 \n",score);
		} else if (score.equals("3") == true) {
			System.out.printf("%s => C학점 \n",score);
		} else if (score.equals("4") == true) {
			System.out.printf("%s => D학점 \n",score);
		} else {
			System.out.printf("%s => F학점 \n",score);
		}
		System.out.printf("The end");
		
		}
	
}		
	
	
	
	

