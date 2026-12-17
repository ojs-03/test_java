package chapter15.p59;

public class ShareData {
	private boolean isEmpty = true;
	private int data;

	public ShareData(int data) {
		this.data = data;
	}

	public synchronized void inputData(int data) throws InterruptedException {
		// 조건이 안맞으면 대기상태(빵 접시에 빵이 있으면 대기)
		// 데이터를 만들고 주는 역할
		if (!isEmpty) {
			// 상대 스레드가 깨우지 않으면 무한대로 대기
			wait();
		}
		this.data = data;
		System.out.printf("입력데이터:%d\n", data);
		this.isEmpty = false;
		// 다른 스레드 wait()상태를 전환
		notify();
	}

	public synchronized void outputdata() throws InterruptedException {
		// 조건이 안맞으면 대기상태(빵 접시에 빵이 없으면 대기)
		// 데이터를 가져가는 역할
		if (isEmpty) {
			wait();
		}
		System.out.printf("출력데이터:%d\n", data);
		this.data = 0;
		this.isEmpty = true;
		notify();

	}

}
