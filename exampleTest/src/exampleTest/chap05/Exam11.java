package exampleTest.chap05;

public class Exam11 {

	public static void main(String[] args) {
		// 동물병원에서 여러 동물의 정보를 관리하는 프로그램
		// 동물마다 이름과 나이 동물 종류에 따라 울음소리
		Dog d = new Dog();
		Cat c = new Cat();
		
		Animal[] a = new Animal[2];
		a[0] = d;
		a[1] = c;
		
		for (int i = 0; i < a.length; i++) {
			System.out.println();
		}
		
		System.out.println(d.getName());
		System.out.println(d.getAge());
		
		System.out.println(c.getName());
		System.out.println(c.getAge());
	}

}
