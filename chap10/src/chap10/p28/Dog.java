package chap10.p28;

public class Dog extends Animal {
	// 멤변(인멤,정멤)
	private int dogCount;

	// 생성자(디생,매생,this통합,부모생성자책임)
	public Dog() {
		this(0,0);
	}
	public Dog(int dogCount, int animalCount) {
		super(animalCount);
		this.dogCount = dogCount;
	}


	// 멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)

	public int getDogCount() {
		return dogCount;
	}

	public void setDogCount(int dogCount) {
		this.dogCount = dogCount;
	}

	@Override
	public String toString() {
		String strData = String.format("animalCount = %d", this.getAnimalCount());
		return "Dog [dogCount=" + dogCount + "," + strData + "]";
	}
	@Override
	public void cry() {
		System.out.println("멍멍");
		
	}
}