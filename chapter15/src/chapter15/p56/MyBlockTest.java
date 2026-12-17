package chapter15.p56;

public class MyBlockTest {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private MyClass myClass;
	private Thread t1;
	private Thread t2;
	private Thread t3;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)

	public MyBlockTest() {
		super();
		this.myClass = new MyClass();
		this.t1 = new Thread() {
			@Override
			public void run() {
				myClass.syncMethod();
			}
		};
		this.t2 = new Thread() {
			@Override
			public void run() {
				myClass.syncMethod();
			}
		};
		this.t3 = new Thread() {
			@Override
			public void run() {
				myClass.syncMethod();
			}
		};
		t1.setName("스레드1");
		t2.setName("스레드2");
		t3.setName("스레드3");
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void theradAllStart() {
		this.t1.start();
		this.t2.start();
		this.t3.start();
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	class MyClass {
		public synchronized void syncMethod() {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
			}
			// 1. 현재 스레드 이름
			System.out.printf("현재스레드이름 : %s\n", Thread.currentThread().getName());
			// 2. outter에 있는 멤버변수 t1,t2,t3스레드 상태출력
			System.out.printf("t1 스레드 상태 : %s\n", t1.getState());
			System.out.printf("t2 스레드 상태 : %s\n", t2.getState());
			System.out.printf("t3 스레드 상태 : %s\n", t3.getState());
			for (long i = 0; i < Long.MAX_VALUE; i++) {

			}
		}
	}
	// 이너인터페이스(정적 이너인터페이스)
}
