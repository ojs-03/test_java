package chapter15.p32;

public class PlusThread extends Thread {

	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private ShareData shareData;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public PlusThread() {
		this(null);
	}

	public PlusThread(ShareData shareData) {
		super();
		this.shareData = shareData;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)

	@Override
	public void run() {
		// 공유자원에 plusData()
		this.shareData.plusData();
		System.out.printf("스레드이름: %s, 공유데이터: %d\n", this.getName(), shareData.data);
	}
}
