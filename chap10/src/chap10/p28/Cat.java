package chap10.p28;

public class Cat extends Animal {
	// 멤변(인멤,정멤)
	private int catCount;

	// 생성자(디생,매생,this통합,부모생성자책임)
	public Cat() {
		this(0, 0);
	}

	public Cat(int catCount, int animalCount) {
		super(animalCount);
		this.catCount = catCount;
	}
	

	// 멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)


	public int getCatCount() {
		return catCount;
	}

	public void setCatCount(int catCount) {
		this.catCount = catCount;
	}

	@Override
	public String toString() {
		String strData = String.format("animalCount = %d", this.getAnimalCount());
		return "Bird [catCount=" + catCount + "," + strData + "]";
	}
	@Override
	public void cry() {
		System.out.println("미야오~");
		
		
	}
}
