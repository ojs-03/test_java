package chap06.p04;

public class CarTest2 {
	// 함수 선언식
	public static void main(String[] args) {
		// 절차지향 방식 자동차 : 순서에 맞춰 단계별로 진행
		// 변수 : 컬러, 엔진종류, 운전자이름, 운전자면허번호
		// 함수 : 운전, 정지

		String color = null;
		String type = null;
		String name = null;
		int no = 0;
		boolean obstacleFlag = false; // 장애물 없음
		
		//프로그램 시작
		// 1. 자동차의 컬러와 엔진을 지정
		color = new String("black");
		type = new String("disel");
		
		// 2. 운전자 정보를 지정
		name = new String("ojs");
		no = 541521;
		
		// 3. 운전자는 자동차를 조작한다
		drive(color,type,name,no);
		
		//4. 장애물 유무 감지
		if (obstacleFlag == true) {
			System.out.printf("장애물이 존재합니다 \n");
			stop(color,type,name,no);
		} else {
			System.out.printf("장애물이 없습니다 \n");
			drive(color,type,name,no);
		}
	}
	
	// 자동차와 관련된 함수
	// 함수 선언식(운전하는 함수)
	public static void drive(String color,String type,String name,int no) {
		// 만약에 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no >=100000 && no <=999999)) {
			System.out.printf("운전자 이름이 등록이 안되었습니다.");
			return;
		}
		// 모든데이터가 잘 들어있다면
		System.out.printf("%6d 번호를 가지고 있는 %s님이 %s %s 엔진을 운전하고 있습니다.\n",no,name,color,type);
		
	}
	
	// 함수 선언식(운전하는 함수)
	public static void stop(String color,String type,String name,int no) {
		// 만약에 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no >=100000 && no <=999999)) {
			System.out.printf("운전자 이름이 등록이 안되었습니다.");
			return;
		}
		// 모든데이터가 잘 들어있다면
		System.out.printf("%6d 번호를 가지고 있는 %s님이 %s %s 엔진을 정지하였습니다. \n",no,name,color,type);
		
	}
}
