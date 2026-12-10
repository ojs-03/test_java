package chap10.p28;

public class AnimalTest2 {

	public static void main(String[] args) {
		// 동시에 다형성을 구현(반복문)
		// 부모객체참조변수는 모든 자식의 번지를 받을 수 있다
		Animal[] aArray = new Animal[] {new Cat(10,20), new Dog(10,30), new Bird(10,40)};
		
		for (int i = 0; i < aArray.length; i++) {
			aArray[i].cry();
			
		}
	}

}
