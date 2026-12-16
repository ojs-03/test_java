package chapter15.p50;

public class ThreadSleepMain {

	public static void main(String[] args) throws InterruptedException {
		// 1. 스레드 객체 생성
		MyThread thread = new MyThread();
		thread.setName("나의스레드");

		// 2. 스레드 실행
		thread.start();

		// 3. 메인스레드를 0.1초 동안 sleep 상태로 설정
		// 메인스레드는 0.1초동안 time-wating빠지다가 runnable 상태로 변경
		// MyThread 3초동안 time-wating 상태에서 2.9초 남은 상태
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s \n스레드 상태 %s \n", thread.getName(), thread.getState());

		// 4. 메인스레드에서 2.9초 남은 나의스레드를 time-wating, 인터럽트를 발생
		thread.interrupt();
		Thread.sleep(100);
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s \n스레드 상태 %s \n", thread.getName(), thread.getState());
	}

}
