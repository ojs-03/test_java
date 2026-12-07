package chap07.p07;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Sorce sorce = new Sorce();

		sorce.setColor("검정색");
		sorce.setCar("SUV");
		sorce.setKm(100000);
		sorce.setYear(2010);
		sorce.setWd(false);

	System.out.printf("%s \n",sorce.toString());
		int returnValue = sorce.sell();
		if (returnValue == -1) {
			System.out.printf("프로그램문제발생 \n");
		} else {

			System.out.printf("프로그램성공 \n");
		}
	}

}
