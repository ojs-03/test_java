package chapter15.p24;

public class MyThread extends Thread {
	@Override
	public void run() {
		//시간지연
		for (int i = 0; i < 2_000_000_000; i++) {
		}
		for (int i = 0; i < 2_000_000_000; i++) {
		}
		for (int i = 0; i < 2_000_000_000; i++) {
		}
		System.out.printf("스레드이름: %s, 우선순위: %d \n", getName(), getPriority());
	}
}
