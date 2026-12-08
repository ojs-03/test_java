package bcd.cde;

import abc.bcd.*;

public class B  {

	public static void main(String[] args) {
		// 다른패키지에 있는(abc,bcd.A가져와서 객체 만들고 실행)
		A a = new A();
		System.out.printf(a.toString());

		A a2 = new A(30, 40);
		System.out.println(a2.toString());
	}

}
