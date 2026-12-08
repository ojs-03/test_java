package chap07.Test;

public class Car {
	// 변수 지정
	String color;
	String car;
	int year;
	int km;
	int crash;
	boolean drvieType;

	// getters, setters 생성

	
	public Car(String color, String car, int year, int km, int crash, boolean drvieType) {
		super();
		this.color = color;
		this.car = car;
		this.year = year;
		this.km = km;
		this.crash = crash;
		this.drvieType = drvieType;
	}

	public void sell() {
		if (km >= 999999 || km <= 0 || year >= 2026 || year <= 2010) {
			System.out.printf("정보를 다시 입력해주세요."); 
			return;
		}
		if (drvieType == true) {
			System.out.printf("판매하는 차량 정보: %s%s, %d년식, %dkm 사륜적용 \n", color, car, year, km);
		} else {
			System.out.printf("판매하는 차량 정보: %s%s, %d년식, %dkm 사륜미적용 \n", color, car, year, km);
		}
	}


	public void deside() {
		if (crash > 5) {
			System.out.printf("등록된 차량을 매입할 수 없습니다. \n");
		} else {
			System.out.printf("등록된 차량을 매입할 수 있습니다. \n");
		}
	}

}
