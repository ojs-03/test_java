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

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getCar() {
		return car;
	}

	public void setCar(String car) {
		this.car = car;
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public boolean isWd() {
		return wd;
	}

	public void setWd(boolean wd) {
		this.wd = wd;
	}

}
