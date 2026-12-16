package chapter15;

import java.awt.Toolkit;

//1.Thread 상속받는다.
public class BeepThread extends Thread {

	//2.오버라이딩을 진행한다.(main함수 == run함수)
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
}
