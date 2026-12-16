package chapter15.p22;

public class ThreadInformationMain {

	public static void main(String[] args) {
		// Thread 를 생성하고, 각각의 스레드 이름을 확인
		for (int i = 0; i < 4; i++) {
			Thread thread = new Thread(); 
			//thread.setName("홍길동스레드"+i);
			System.out.printf("스레드이름 : %s \n", thread.getName());
			thread.start();
		}

		Thread mainThread = Thread.currentThread();
		System.out.printf("메인스레드이름 : %s \n", mainThread.getName());
	}

}
