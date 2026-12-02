package chap01.p65;

public class TemplateString {

	public static void main(String[] args) {
		// javascrpit => `당신의 나이는 ${age}입니다.
		// java => System.out.printf("당신의 나이는 %d 입니다",age);
		// 정수: %d / 실수: %f / 문자열: %s / 문자: %c
		int age = 30;
		System.out.printf("당신의 나이는 %d 입니다 \n", age);

		String name = "오준석";
		System.out.printf("당신의 이름은 %s 입니다 \n", name);

		double grade = 4.5;
		System.out.printf("당신의 학점은 %.1f 입니다 \n", grade);

//		`당신의 이름은 ${오준석}이고 나이는 ${24}세이고 학점은 ${4.5}입니다.`

		System.out.printf("당신의 이름은 %s이고 나이는 %d세이고 학점은 %.1f입니다. \n", name, age, grade);

//		정수값을 10진법 %d, 8진법, %o, 16진법 %x, 표현이 가능하다
		System.out.printf("당신의 나이는 %d세이고 10진법으로는 %d이다. \n",age,age);
		System.out.printf("당신의 나이는 %d세이고 8진법으로는 %o이다. \n",age,age);
		System.out.printf("당신의 나이는 %d세이고 16진법으로는 %x이다. \n",age,age);

	}

}
