package chap10.p08;

//부모:Human
public class Worker extends Human {

	// 멤버변수(인스턴스, 정적)
	private int workerId;

	// 생성자(디폴드생성자, 매개생성자, 오버로딩-this통합) , 부모
	// 자식은 반드시 부모생성자를 책임진다(부모매개변수가 많은것)
	public Worker() {
		this(0, null, 0);
	}

	public Worker(int workerId, String name, int age) {
		super();
		this.workerId = workerId;
	}

	// 멤버함수(인스턴스,정적: getter, setter, cal, print)
	public int getWorkerId() {
		return workerId;
	}

	public void setWorkerId(int workerId) {
		this.workerId = workerId;
	}

	@Override
	public String toString() {
		String strData = String.format("name = %s, age = %d", super.getName(), super.getAge());
		return "Worker [workerId=" + workerId + "," + strData + "]";
	}

}
