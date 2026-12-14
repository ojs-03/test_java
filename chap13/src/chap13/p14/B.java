package chap13.p14;

public class B implements C {

	@Override
	public void bcd() {
		System.out.printf("자식의 오버라이딩된 bcd()\n");

	}
	public void cde() {
		System.out.printf("B객체의 멤버함수 cde()\n");
		
	}
}
