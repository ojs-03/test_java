package chap06.p05;

public class CarTest2 {
	// 함수 선언식
	public static void main(String[] args) {
		// 절차지향 방식 자동차 : 순서에 맞춰 단계별로 진행
		// 변수 : 컬러, 엔진종류, 운전자이름, 운전자면허번호
		// 함수 : 운전, 정지

		Car car = new Car();
		
		//프로그램 시작
		// 1. 자동차의 컬러와 엔진을 지정
		car.setColor("빨간");
		car.setType("디젤");
		
		// 2. 운전자 정보를 지정
		car.setName("홍길동");
		car.setNo(234567);
		
		// 3. 운전자는 자동차를 조작한다
		car.drive();
		
		//4. 장애물 유무 감지
		car.setObstacleFlag(false);
		
		if (car.isObstacleFlag() == true) {
			System.out.printf("장애물이 존재합니다 \n");
			car.stop();
		} else {
			System.out.printf("장애물이 없습니다 \n");
			car.drive();
		}
}
}