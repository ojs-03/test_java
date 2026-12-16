package chapter15.p24;

public class PriorityMain {

	public static void main(String[] args) {
		// 스레드 10개만들어서 동시에 돌린다.
		// 누가먼저 종료가 되는지 확인
		for (int i = 0; i < 10; i++) {
			MyThread myThread = new MyThread();
			myThread.setName("스레드"+i);
			if (i == 9) {
				myThread.setPriority(Thread.MAX_PRIORITY);
			}
			myThread.start();
		}

		System.out.println("The end = 메인스레드종료");
	}

}
