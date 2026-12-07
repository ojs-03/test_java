package chap06.p05;

public class Car {
	// 멤버변수
	String color;
	String type;
	String name;
	int no;
	boolean obstacleFlag;

	//멤버함수: getter, setter, 계산함수
	
	// 운전 멤버함수
	public void drive() {

		if (name == null || name.equals("") || !(no >= 100000 && no <= 999999)) {
			System.out.printf("운전자 이름이 등록이 안되었습니다.");
			return;
		}

		System.out.printf("%6d 번호를 가지고 있는 %s님이 %s %s 엔진을 운전하고 있습니다.\n", no, name, color, type);

	}

	// 정지 멤버함수
	public void stop() {

		if (name == null || name.equals("") || !(no >= 100000 && no <= 999999)) {
			System.out.printf("운전자 이름이 등록이 안되었습니다.");
			return;
		}

		System.out.printf("%6d 번호를 가지고 있는 %s님이 %s %s 엔진을 정지하였습니다. \n", no, name, color, type);

	}

	
	
	// getters, setters 함수
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public boolean isObstacleFlag() {
		return obstacleFlag;
	}

	public void setObstacleFlag(boolean obstacleFlag) {
		this.obstacleFlag = obstacleFlag;
	}


}
