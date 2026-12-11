package exampleTest.chap01;

import java.util.Scanner;

import javax.print.attribute.IntegerSyntax;

public class Exam01 {

	public static void main(String[] args) {
		// 이름, 성별, 나이, 키를입력받아 각각의값을 변수에담고 출력하세요.
		// 힌트) 문자열에서 특정문자를 추출하고자 할 경우: charAt(위치) 활용
		
		//키보드에서 값을 입력받는 기능
		Scanner scan = new Scanner(System.in);
		
		System.out.print("이름을 입력하세요 : ");
		String name = scan.nextLine();
		
		System.out.print("성별을 입력하세요 (남/여) : ");
		String gender = scan.nextLine();
		
		System.out.print("나이을 입력하세요 : ");
		String strAge = scan.nextLine();
		int age = Integer.parseInt(strAge);
		
		System.out.print("키를 입력하세요(cm) : ");
		String strHieght = scan.nextLine();
		double hieght = Double.parseDouble(strHieght);
		
		System.out.print("문자 : ");
		String str = scan.nextLine();
		char data = str.charAt(0);
		System.out.printf("%c nuicode = %d \n",data,(int)data);
		
		System.out.printf("-이름: %s \n",name);
		System.out.printf("-성별: %c \n",gender.charAt(0));
		System.out.printf("-나이: %d \n",age);
		System.out.printf("-키: %.1f \n",hieght);

	}

}
