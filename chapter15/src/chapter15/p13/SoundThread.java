package chapter15.p13;

public class SoundThread implements Runnable{

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.printf("땡 \n");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트예외처리");
			}
		}
		System.out.println("SoundThread 종료");
	}
}
