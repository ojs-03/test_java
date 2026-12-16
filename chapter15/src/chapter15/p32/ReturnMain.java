package chapter15.p32;

public class ReturnMain {

	public static void main(String[] args) {
		// return
		// 함수를 시작하고 => 돌아가라, 끝났다. 돌려주는값(9가지타입 + void)
		// 함수안 에서만 사용
		// 함수를 실행하려면 누군가가 함수를 불러야한다
		// main() jvm 불러준다
		System.out.println(1);
		System.out.println(2);
		int num = sum(10);
//		System.out.printf("sumValue = %d \n", sumValue);
	}

	public static int sum(int num) {
		int sumValue = 0;
		for (int i = 0; i < num + 1; i++) {
			if(i==5) {
				return -1;
			}
			sumValue = sumValue + i;
		}
		return 0;
	}

}
