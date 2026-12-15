package chap14.p27;

public class A {
	private int a;
	
	public A() {
		this(0);
	}

	public A(int a) {
		super();
		this.a = a;
	}
	
	public void abc(int num) throws MyException {
		bcd(num);
	}

	public void bcd(int num) throws MyException {
	
			if (num >=0 && num <= 100) {
				System.out.println("정상입력");
			} else {
				//연산 오류, 배열범위초과, Null
				throw new MyException("잘못된입력");
			}
		
		
	}
	
	
	
}
