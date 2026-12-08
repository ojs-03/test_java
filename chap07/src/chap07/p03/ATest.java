package chap07.p03;

public class ATest {

	public static void main(String[] args) {
		// A 객체를 생성
		A a = new A(3,4);
		
		//멤버변수 m=3 n=4 저장
		//a.setM(3);
		//a.setN(4);
		
		//멤버변수 m,n을 출력
		System.out.printf("a.m = %d \n", a.getM());
		System.out.printf("a.n = %d \n", a.getN());

		//멤버함수 work1() , work2() 콜하여 사용
		a.work1();
//		a.work2(10);
	}

}
