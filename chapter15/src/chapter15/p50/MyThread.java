package chapter15.p50;

public class MyThread extends Thread {

	@Override
	public void run() {
		// 1. 스레드 실행도중에 3초간 sleep 상태로 빠진다.
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// 2. 다른스레드가 현재스레드 sleep(3초기다리던중)인터럽트를 발생시켜 해제
			System.out.printf("3초간 sleep중 인터럽트 발생이되서 sleep 상태 해제됨");
			for (long i = 0; i < 1_000_000_000_000_000_000L; i++) {

			}
		}
	}
}
