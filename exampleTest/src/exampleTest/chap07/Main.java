package exampleTest.chap07;

import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) {
		Set<Test> s = new HashSet<Test>();
		s.add(new Test("홍길동", 30, "1234"));
		s.add(new Test("김길동", 35, "1235"));
		s.add(new Test("구길동", 40, "1236"));
		s.add(new Test("홍길동", 32, "1237"));
		s.add(new Test("이길동", 38, "1238"));
		s.add(new Test("고길동", 34, "1235"));

		
		for (Test test : s) {
			test.inform();
		}
		
		int age = 0;
		for (Test test : s) {
			age = age + test.getAge();
		}
		System.out.printf("회원의 평균연령 %d\n",age/s.size());
		
		for (Test test : s) {
			if (test.getAge() <= 35) {
				System.out.printf("id:%s, %s회원님 이벤트확인해주세요\n",test.getId(),test.getName());
			} else {
				System.out.printf("id:%s, %s회원님 이벤트가 없습니다.\n",test.getId(),test.getName());

			}
		}
		
	}

}
