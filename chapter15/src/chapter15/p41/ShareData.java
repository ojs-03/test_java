package chapter15.p41;

public class ShareData {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public synchronized void abc() {
		for (int i = 0; i < 3; i++) {
			System.out.printf("%d sec\n", i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}

		}
	}

	public synchronized void bcd() {
		for (int i = 0; i < 3; i++) {
			System.out.printf("%d 초\n", i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}

		}
	}

	public void cde() {
		synchronized (new Object()) {
			for (int i = 0; i < 3; i++) {
				System.out.printf("%d 번째\n", i);
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
				}
			}

		}
	}
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
