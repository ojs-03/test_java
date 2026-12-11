package chap12.p28;

public class InterfaceMain {

	public static void main(String[] args) {
		//C객체를 만들고 추상메소드를 콜
		C c = new C();
		//c.abc();
		//c.append();
	
		A a = c;
		a.append();
		
		// A인터페이스에 정적메소드를 콜한다
		A.staticAbc(); 
	}

}
