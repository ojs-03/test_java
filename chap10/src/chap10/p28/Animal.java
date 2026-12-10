package chap10.p28;

public class Animal {
	// 멤변(인멤,정멤)
	private int animalCount;
	int m = 10;
	public static int sm = 11;

	// 생성자(디생,매생,this통합,부모생성자책임)
	public Animal() {
		this(0);
	}

	public Animal(int animalCount) {
		super();
		this.animalCount = animalCount;
	}

	// 멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)
	
	public static void staticPrint() {
		int sum = Animal.sm + 10;
		System.out.printf("Animal 정적멤버함수 sum = %d \n",sum);
	}
	
	public int getAnimalCount() {
		return animalCount;
	}

	public void setAnimalCount(int animalCount) {
		this.animalCount = animalCount;
	}

//	@Override
//	public String toString() {
//		return "Animal [animalCount=" + animalCount + "]";
//	}
	
	public void cry() {
		System.out.println("Animals 소리내고있습니다");
	}
}
