package chap07.p14;

//실행클래스
public class StaticTest {
	//인스턴스 멤버변수
	int no =10;
	
	//정적멤버함수(main): StaticTest 클래스가 객체가 되지 않아도, 사용가능
	//정적멤버함수는 인스턴스 멤버변수와, 인스턴스 멤버함수는 절대로 부를수 없다.
	public static void main(String[] args) {
		//System.out.printf("인스턴스멤버변수 no = %d \n",no);
		//printArray();
		int[] array = new int[] {10,20,30};
		staticPrintArray(array);
		System.out.printf("%s \n", "*".repeat(30));
		staticModifyArray(array);
		staticPrintArray(array);

	}
	
	//배열값에 *2 저장해주는 함수
	public static void staticModifyArray(int[] array) {
		array[0] = array[0] * 2;
		array[1] = array[1] * 2;
		array[2] = array[2] * 2;
	}
	
	
	
	
	// 정적멤버함수
	public static void staticPrintArray(int[] array) {
		System.out.println("정적멤버함수 staticPrintArray()");
		for (int i = 0; i < array.length; i++) {
			System.out.printf("array[%d] = %d \n",i,array[i]);
		}
	}
	//인스턴스멤버함수(StaticTest 클래스 new 할 때 힙영역에 등록되 사용가능)
	public void printArray() {
		System.out.println("인스턴스멤버함수 printArray()");
	}
}
