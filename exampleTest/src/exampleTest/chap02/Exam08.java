package exampleTest.chap02;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Exam08 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String pattern = "^[0-9]{6}-[1-4]{1}[0-9]{6}$"; // 숫자만
		
		try {
		// 1. 주민번호 패턴매칭

			// 2. 주민번호입력(패턴검색)
			System.out.println("주민번호입력: ");
			String idNum = scan.nextLine();
			boolean flag = Pattern.matches(pattern, idNum);
			if (flag == false) {
				throw new IdNumPatternException("주민번호 패턴 예외 발생");
			}

			// 3. 남,여 구분
			char gender = idNum.charAt(7);
			switch (gender) {
			case '1':
			case '3':
				System.out.println("남자");
				break;
			case '2':
			case '4':
				System.out.println("여자");
				break;
			default:
				System.out.println("성별 구별이 안됨");
			}
		
		} catch (IdNumPatternException e) {
			System.out.println("주민번호 패턴 예외 발생");
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("예외 발생");
			e.printStackTrace();
		} finally {
			if (scan != null) {
				scan.close();
			}
		}
	}
}
		
		


