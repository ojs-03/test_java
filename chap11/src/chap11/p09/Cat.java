package chap11.p09;

public class Cat extends Animal {
	public Cat(int no) {
		super(no);
	}

	@Override
	public void cry() {
		System.out.println("cat cry() 함수");
		
	}
	
}
