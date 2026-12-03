package chap02.p12;

public class DataTest {

	public static void main(String[] args) {
		// 실수형범위 한도 테스트(float) : 소수점자리수 대략 6자리 정밀도
		float fData = 1.000001123456f;
		System.out.printf("fData = %f \n", fData);
		
		// 실수형범위 한도 테스트(double) : 소수점자리수 대략 자리 정밀도
		double dData = 1.12345678901234567890;
		System.out.printf("dData = %.20f \n", dData);
	}

}
