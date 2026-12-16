package chapter15.p48;

import java.util.Iterator;

public class MyThread extends Thread {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private boolean yieldFlag;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public MyThread() {
		this(false);
	}

	public MyThread(boolean yieldFlag) {
		super();
		this.yieldFlag = yieldFlag;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public boolean isYieldFlag() {
		return yieldFlag;
	}

	public void setYieldFlag(boolean yieldFlag) {
		this.yieldFlag = yieldFlag;
	}

	@Override
	public void run() {
		// 1. 무한반복문
		while (true) {
			// 2. 양보선택, 일을선택
			if (yieldFlag == true) {
				Thread.yield();
			} else {
				System.out.printf("스레드이름 %s 실행\n", this.getName());
				for (long i = 0; i < 1_000_000L; i++) {

				}
			}
		}
	}
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)

	// 이너인터페이스(정적 이너인터페이스)
}
