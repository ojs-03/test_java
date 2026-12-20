package chap10.prac2;

class A {
}

class B extends A {
}

class C extends B {
}

class D extends B {
}

public class main {

	public static void main(String[] args) {
		// 업캐스팅

		A ac = new C(); // C-> A 업캐스팅 (자동)
		B bc = new C(); // C-> B 업캐스팅 (자동)

		B bb = new B(); // B 객체생성
		A a = bb; // B -> A 업캐스팅
		
		
		// 다운캐스팅 안되는 경우
		A aa = new A();
		//B b = (B)aa; // A -> B 다운캐스팅 시도
		//C c = (C)aa; // A -> C 다운캐스팅 시도
		
		// 다운캐스팅이 가능한경우
		C cc1 = (C)bc; // B -> C 다운캐스팅
		C cc = (C)ac; // A -> C 다운캐스팅
		
		
		// 만약 객체 생성시 업캐스팅을 사용하지 않고 했다면
		D dd = (D)aa;
		D dd1 = (D)bb;
	}

}
