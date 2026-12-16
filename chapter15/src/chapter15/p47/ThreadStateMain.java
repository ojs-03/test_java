package chapter15.p47;

public class ThreadStateMain {

	public static void main(String[] args) {
		// 1. 스레드 상태를 점검하는 변수 선언
		// Enum : 상수값을 클래스화 시킨것
		Thread.State state;

		// 2. 스레드객체를 생성(3번방식) 부 = 자(익명이너클래스)
		Runnable run1 = new Runnable() {
			@Override
			public void run() {
				for (long i = 0; i < 1000_000_000_000L; i++) {
				}
			}
		};
		Thread thread = new Thread(run1);

		// 3. new 상태를 점검한다
		state = thread.getState();
		System.out.printf("현재 스레드 상태 : %s \n", state);

		// 4. 스레드를 start상태를 출력
		thread.start();
		state = thread.getState();
		System.out.printf("현재 스레드 상태 : %s \n", state);
		
		// 5. 스레드 .join() -> Terminated 상태로 끝남
		try {
			thread.join();
			state = thread.getState();
			System.out.printf("현재 스레드 상태 : %s \n", state);
		} catch (InterruptedException e) {}
	}

}
