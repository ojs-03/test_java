package chap10.p28;

public class AnimalTest3 {

	public static void main(String[] args) {
		// Animal 객체를 만들어서 m 멤버변수출력
		Animal a = new Animal();
		Animal.staticPrint();
		Object o1 = new Animal();
		Object o2 = new Dog();
		Object o3 = new Cat();
		Object o4 = new Bird();
		
		// Bird 객체를 만들어서 m 멤버변수출력
		//부모.정적메소드 , 자식.정저메소드
		Bird b = new Bird();
		Bird.staticPrint();
		
		// Bird 객체를 만들어서 m Animal의 멤버변수출력
//		System.out.printf("((Animal)a).m = %d \n",((Animal)bird).m);
		
		// Animal a = new Bird() 부모참조변수 = 자식의 번지
		// 오버라이딩을 하면 a.cry() => Animal.cry아닌 Bird.cry가 출력
		// a.m  자식.m
		Animal a2 = new Bird();
		Animal.staticPrint();
//		System.out.printf("b.sm = %d \n",Animal.sm);
//		a2.cry();
//		System.out.printf("a2.m = %d \n",((Bird)a2).m);
	}

}
