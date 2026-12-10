package chap10.p27;

public class OverridingTest {

	public static void main(String[] args) {
		// A객체 생성하고 print()
		A a = new A(20);
		a.print();

		
		// B객체 생성하고 print()
		B b = new B(10,100);
		b.print();

		// A a = 자식주소 upcasting 발생해서 print()
		A a2 = b;
		System.out.printf("A.aData = %d \n",a2.getaData());
		a2.print();
			
		
	}
}
