package homework01;

public class Switch {

	public static void main(String[] args) {
		int score = 6;
		switch (score) {
		case 1:
			System.out.printf("%s \n","A등급입니다.");
			break;
			
		case 2:
			System.out.printf("%s \n","B등급입니다.");
			break;
			
		case 3:
			System.out.printf("%s \n","C등급입니다.");
			break;
			
		case 4:
			System.out.printf("%s \n","D등급입니다.");
			break;
		

		default:System.out.printf("%s \n","F등급입니다.");
			break;
		}
	}

}
