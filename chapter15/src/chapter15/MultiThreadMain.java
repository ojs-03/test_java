package chapter15;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지 일을 진행한다.
		//(숫자를 0 ~ 4 까지 출력한다. 1초간격으로 진행)
		//비프음 소리를 1초간격으로 5번출력한다. 
		
		//3. 스레드객체를 만든다.
		BeepThread bt = new BeepThread();
		SoundThread st = new SoundThread(); 
		
		//4.동시에 실행한다.
		bt.start();
		st.start();
		
		System.out.println("The end!");
	}

}
