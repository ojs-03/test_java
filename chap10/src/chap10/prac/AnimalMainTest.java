package chap10.prac;

public class AnimalMainTest {

	public static void main(String[] args) {
		// 부모클래스 Animal객체를 생성하고 출력
		Animal a = new Animal("동물이름", 10);
		// 객체의 필드에 저장되어 있는 값을 새로운 값으로 변경하는 메서드
		a.setName("매개변수값 변경");
		a.setAge(100);
		a.eat();
		a.sleep();
		System.out.printf("%s\n",a);
		
		// 자식 Cat객체생성
		Cat c = new Cat("야옹", "고양이", 3);
		c.setName("고양이");
		c.setAge(3);
		c.setAct("야옹");
		c.eat();
		c.sleep();
		System.out.printf("%s\n",c);
		
		// 자식 Dog객체생성
		Dog d = new Dog();
		d.setName("강아지");
		d.setAge(4);
		d.setAct("멍멍");
		d.eat();
		d.sleep();
		System.out.printf("%s\n",d);
	}

}
