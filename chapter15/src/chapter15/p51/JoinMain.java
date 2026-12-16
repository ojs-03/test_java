package chapter15.p51;

public class JoinMain {

	public static void main(String[] args) throws InterruptedException {
		// 두개 스레드 생성, 실행
		MyThread1 myThread1 = new MyThread1();
		myThread1.setName("스레드1");
		MyThread2 myThread2 = new MyThread2(myThread1);
		myThread2.setName("스레드2");

		// 일정시간동안 자신의 일을 실행
		myThread1.start();
		// myThread1이 작업하도록 3초동안 대기상태
		// 3초 이후 자신의 일을 실행한다
		myThread2.start();

		// 메인스레드 0.1초동안 sleep 상태로 변경
		Thread.sleep(100);
		// 두개의 스레드 상태값을 확인해서 출력
		System.out.printf("%s, %s \n", myThread1.getName(), myThread1.getState());
		System.out.printf("%s, %s \n", myThread2.getName(), myThread2.getState());

		// 메인스레드가 mtyThread2 인터럽트 설정
		myThread2.interrupt();

		// 메인스레드 0.1 sleep 상채로 변경
		Thread.sleep(100);
		System.out.printf("%s, %s \n", myThread1.getName(), myThread1.getState());
		System.out.printf("%s, %s \n", myThread2.getName(), myThread2.getState());
	}

}
