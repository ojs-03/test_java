package chap10.p28;

public class Bird extends Animal {
	// 멤변(인멤,정멤)
	private int birdCount;
	int m = 20;
	public static int sm = 21;
	
	// 생성자(디생,매생,this통합,부모생성자책임)
	public Bird() {
		this(0, 0);
	}

	public Bird(int birdCount, int animalCount) {
		super(animalCount);
		this.birdCount = birdCount;
	}

	// 멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)

	public static void staticPrint() {
		int sum = Bird.sm + 10;
		System.out.printf("Bird 정적멤버함수 sum = %d \n",sum);
	}
	
	public int getBirdCount() {
		return birdCount;
	}

	public void setBirdCount(int birdCount) {
		this.birdCount = birdCount;
	}

	@Override
	public String toString() {
		String strData = String.format("animalCount = %d", this.getAnimalCount());
		return "Bird [birdCount=" + birdCount + "," + strData + "]";
	}
	@Override
	public void cry() {
		System.out.println("짹짹");
		
	}
}
