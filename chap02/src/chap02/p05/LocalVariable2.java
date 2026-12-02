package chap02.p05;

public class LocalVariable2 {

	public static void main(String[] args) {
		// 지역변수 차이점을 비교
		int numVaule1 = 3;

		if (numVaule1 > 1) {
			int numVaule2 = 4;
			System.out.printf("지역변수 numValue = %d \n", numVaule1);
			System.out.printf("지역변수 numValue2 = %d \n", numVaule2);

		}

		System.out.printf("지역변수 numValue = %d \n", numVaule1);
//		System.out.printf("지역변수 numValue2 = %d \n", numVaule2);
	}

}
