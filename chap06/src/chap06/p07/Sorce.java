package chap06.p07;

public class Sorce {

	// 자동차 주문 (색상,차종류,키로수,연식,4륜)
	String color;
	String car;
	int km;
	int year;
	boolean wd;

	public int sell() {

		if (year >= 2026 || year < 2010 || (km <= 0 || km >= 999999)) {
			System.out.printf("정보를 다시 입력해주세요");
			return -1;
		}
		if (wd == true) {
			System.out.printf("판매하는 차량정보 : 색상: %s, 분류: %s, 주행거리:%d, 연식:%d 사륜: 적용 ", color, car, km, year);
		} else {
			System.out.printf("판매하는 차량정보 : 색상: %s, 분류: %s, 주행거리:%d, 연식:%d 사륜: 미적용 ", color, car, km, year);
		}
		return 1;
	}

	@Override
	public String toString() {
		return "판매하는 차량정보 : [" + color + ", " + car + ", " + km + ", " + year + "]";
	}

	public Sorce(String color, String car, int km, int year, boolean wd) {
		super();
		this.color = color;
		this.car = car;
		this.km = km;
		this.year = year;
		this.wd = wd;
	}

}
