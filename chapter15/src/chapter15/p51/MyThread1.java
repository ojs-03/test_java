package chapter15.p51;

public class MyThread1 extends Thread {
	@Override
	public void run() {
		// 일정시간동안 일을 진행한다
		for (long i = 0; i < 1_000_000_000_000_000_000L; i++) {

		}
	}
}

class MyThread2 extends Thread {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private MyThread1 myThread1;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public MyThread2() {
		this(null);
	}

	public MyThread2(MyThread1 myThread1) {
		super();
		this.myThread1 = myThread1;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public MyThread1 getMyThread1() {
		return myThread1;
	}

	public void setMyThread1(MyThread1 myThread1) {
		this.myThread1 = myThread1;
	}

	@Override
	public void run() {
		// 1. myThread1 스레드를 실행하는데 myThread2로부터 3초 보장 요구
		// mythread2는 3초동안 time-wating 상태로 전환
		try {
			myThread1.join(3000);
		} catch (InterruptedException e) {
			System.out.printf("join중 인터럽트 발생\n");
			for (long i = 0; i < 1_000_000_000_000_000_000L; i++) {

			}
		}
	}
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)

}