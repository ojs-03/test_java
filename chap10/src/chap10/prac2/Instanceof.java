package chap10.prac2;

class AA{}
class BB extends AA{}


public class Instanceof {

	public static void main(String[] args) {
		// instanceof 사용해 캐스팅 가능 유무 판단
		
		AA a = new AA();
		BB b = new BB();
		
		System.out.println(a instanceof AA); // true
		System.out.println(a instanceof BB); // false
		
		System.out.println(b instanceof BB); // true
		System.out.println(b instanceof AA); // true 
				
		AA aa = new BB();
		BB bb = (BB)aa;
		System.out.println(bb instanceof AA); //true
		
		// - 자식 객체는 부모 타입에 해당한다. (true)
		// - 부모 객체는 자식 타입에 해당하지 않는다. (false)
		// - 업캐스팅 여부와 관계없이 실제 객체를 기준으로 판단한다.
	}

}
