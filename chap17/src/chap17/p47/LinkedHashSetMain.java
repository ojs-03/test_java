package chap17.p47;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetMain {
	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : 가, 나, 다, 라, 마, 바, 사, 다
		Set<String> al = new LinkedHashSet<String>();
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		al.add("다");
		System.out.printf("set toString : %s \n", al.toString());

		// 2.제거 [가, 나, 다, 라, 마, 바, 사] 다, 마 제거한다.
		al.remove("다");
		al.remove("마");
		System.out.printf("al.remove(다),al.remove(마):\n %s \n", al.toString());

		// 3.추가 [가, 나, 라, 바, 사] "라"위치에 "차"추가 => set 인덱스없기때문에 안됨.
		// al.add(2, "차");
		al.add("차");
		System.out.printf("al.add(차): %s \n", al.toString());

		// 4.다른 리스트를 현재 리스트 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타] => [가, 나, 차, 라, 바, 사, 카, 타]
		Set<String> al2 = new LinkedHashSet<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2)+[카, 타]: %s \n", al.toString());

		// 5.다른 리스트를 현재 리스트 2번째 위치(나)에 추가 => Set 인덱스가 없어서 안됨.
		// [가, 나, 차, 라, 바, 사, 카, 타] + [파, 하]
		// [가, 파, 하, 나, 차, 라, 바, 사, 카, 타]
		Set<String> al3 = new LinkedHashSet<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(al3);
		System.out.printf("al.addAll(al3)+[파, 하]:\n %s \n", al.toString());

		// 6 변경 [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 2번째 파 -> 아 변경
		// al.set(1,"아") 이 내용은 set 은 인덱스가 없으므로 안됨.(remove와 add 사용함)
		// al.set(1,"아");
		al.remove("파");
		al.add("아");
		System.out.printf("al.remove(파) al.add(아):\n %s \n", al.toString());

		// 7. 삭제 [가, 아, 하, 나, 차, 라, 바, 사, 카, 타] 아 를삭제 index 되지 않기
		// 때문에 Object를 통해서 삭제
		// [가, 하, 나, 차, 라, 바, 사, 카, 타]
		// al.remove(1);
		al.remove("아");
		System.out.printf("al.remove(아): %s \n", al.toString());

		// 8. 삭제 [가, 하, 나, 차, 라, 바, 사, 카, 타] 카를 제거, Object를 삭제
		// [가, 하, 나, 차, 라, 바, 사, 타]
		al.remove("카");
		System.out.printf("al.remove(카): %s \n", al.toString());

		// 9. 모두삭제
		// [ ]
		al.clear();
		System.out.printf("al.clear(): %s \n", al.toString());

		// 10. 내용이 하나도 없나요?
		System.out.printf("al.isEmpty(): %b \n", al.isEmpty());

		// 11. 사이즈을 체크한다.
		System.out.printf("al.size(): %d \n", al.size());

		// 12. 가, 나, 다 추가하고, 내용을 반복문을 출력한다.
		// set 인덱스가 없기 때문에 반복문을 통해서 가져올 방법이 없다.
		// 향상된 for문을 활용해서 가져온다. => for each문
		al.add("가");
		al.add("나");
		al.add("다");
		for (String str : al) {
			System.out.printf("%-4s", str);
		}
		System.out.println();

		// 12-2. 가, 나, 다 추가하고, 내용을 반복문을 출력한다.
		// set 인덱스가 없기 때문에 반복문을 통해서 가져올 방법이 없다.
		// 향상된 for문을 활용해서 가져온다. => for each문
		// 향상된 for문이 등장하기 전 사용한 방법
		HashSet<String> set = new LinkedHashSet<String>();
		set.add("가");
		set.add("나");
		set.add("다");
		// 1) HashSet => Interator<T> 변경
		Iterator<String> iterator = set.iterator();
		// 2) 반복문 활용해서 출력한다.
		while (iterator.hasNext() == true) {
			String str = (String) iterator.next();
			System.out.printf("%-4s", str);
		}

		System.out.println();

		// 13. LinkedHashSet을 배열로 만들고 배열내용을 출력한다.
		// [가, 나, 다]
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr = al.toArray() :\n %s \n", Arrays.toString(objArr));

		// 14. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[] 받는다.
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("String[] str = al.toArray(new String[0]) :\n %s \n", Arrays.toString(strArr));

		// 15. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다.
		String[] strArr2 = al.toArray(new String[4]);
		System.out.printf("String[] str = al.toArray(new String[4]) :\n %s \n", Arrays.toString(strArr2));

		// 16 배열을 Set변경한다. String[] strArr4 = new String[]{"다", "라", "바"}
		// => HashSet<String>
		// 조심(정적리스트): 삭제, 추가안됨, 수정됨 => 이 모든것을 다 되게 진행하고자 할때
		String[] strArr4 = new String[] { "다", "라", "바" };
		HashSet<String> al5 = new LinkedHashSet<String>(Arrays.asList(strArr4));
		System.out.printf("HashSet<String>(Arrays.asList(strArr4)) :\n %s \n", al5.toString());
		al5.add("사");
		al5.remove("다");
		System.out.printf("al5.add(사) al5.remove(다) :\n %s \n", al5.toString());

		// 17. set내용중에 원하는 객체가 있는지 체크하는 함수
		// contians(Object obj)
		// al5 [바, 라, 사]
		System.out.printf("al5.add(사) al5[바, 라, 사] = al5.contains(바):\n %s \n", al5.contains("바"));
		System.out.printf("al5.add(사) al5[바, 라, 사] = al5.contains(가):\n %s \n", al5.contains("가"));

		//18. new String("가"), new String("나"), new String("다") 추가
		Set<String> set2 = new LinkedHashSet<String>();
		set2.add("가");
		set2.add("나");
		set2.add("다");
		set2.add("가");
		System.out.printf("set2 toString : %s \n", set2.toString());
		
		Set<Student> set3 = new LinkedHashSet<Student>();
		set3.add(new Student(1, "홍길동"));
		set3.add(new Student(2, "기길동"));
		set3.add(new Student(3, "리길동"));
		set3.add(new Student(1, "홍길동"));
		System.out.printf("set3 toString : %s \n", set3.toString());
	}
}
