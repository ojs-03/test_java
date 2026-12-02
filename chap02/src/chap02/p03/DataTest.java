package chap02.p03;

public class DataTest {

	public static void main(String[] args) {
		// 정수형변수에 나이값을 저장
		int age;
		age = 30;
		// 문자열객체참조변수에 "홍길동"문자열객체 저장
		String name = new String("홍길동");
		
		//정수형변수와 문자열객체참조변수 출력
		System.out.printf("나이는 %d이고 이름은 %s입니다. \n",age,name);
		
		//문자열 객체참조변수에 저장되어 있는 주소를 출력 System.identityHashCode()
		int nameAddress = System.identityHashCode(name);
		System.out.printf("name의 문자욜객체참조변수에 저장된 주소 %d 입니다.",nameAddress);
		
	}

}
