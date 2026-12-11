package chap13.p08;

import chap13.p08.A.InnerSa;

public class InnerMain {

	public static void main(String[] args) {
		// 인스턴스멤버이너 클래스 객체를 생성시키는 방법
		//Outer a = new Outer();
		//Outer.Inner b = Outer.new Inner();
		
		//정적멤버클래스 객체를 생성하는 법
		//Outter.Inner a = new Outter.Inner();
		A.InnerSa sia = new A.InnerSa();
		sia.bcd();
		System.out.printf("InnerSa.ssia = %d \n",InnerSa.ssia);
	}

}
