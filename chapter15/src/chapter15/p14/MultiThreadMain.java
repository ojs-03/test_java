package chapter15.p14;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지 일을 진행한다.
		//(숫자를 0 ~ 4 까지 출력한다. 1초간격으로 진행)
		//비프음 소리를 1초간격으로 5번출력한다. 
		
		//3. 스레드객체를 만든다.
		//부 = 자
		Runnable run1 = new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					Toolkit.getDefaultToolkit().beep();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.out.println("인터럽트예외처리");
					}
				}
			}
		};
		
		Runnable run2 = new Runnable() {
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
			}
		};
		
		//4.동시에 실행한다.
		// public Thread(Runnable task) {
		Thread myThread1 = new Thread(run1);
		Thread myThread2 = new Thread(run2);
		myThread1.start();
		myThread2.start();
		
		System.out.println("The end!");
	}

}
