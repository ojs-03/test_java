package chap11.p09;

public class AbstarctTest {

	public static void main(String[] args) {
		//추상클래스로 객체생성을 할 수 없다.
		//추상클래스는 반드시 자식을 통해서만 객체를 생성할 수 있다
		//Animal animal = new Animal();
		
		// 다형성 구현
		Animal[] aArray = new Animal[] {new Cat(10), new Bird(20), new Dog(30)};
		
		for (int i = 0; i < aArray.length; i++) {
			aArray[i].cry();
			System.out.printf("aArray[%d].getNo() = %d \n",i,aArray[i].getNo());
			
		}
	}

}
