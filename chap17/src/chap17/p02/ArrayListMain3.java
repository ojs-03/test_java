package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain3 {

	public static void main(String[] args) {
		// List(ArrayList, LinkedList, Vector)
		// ArrayList 생성 -> 가, 나, 다, 라, 마, 바, 사
		ArrayList<String> al = new ArrayList<String>();

		// 1.삽입
		al.add("가");
		al.add("나");
		al.add("다");
		System.out.println(al.toString());
		// 2. 제거 (다, 제거)
		al.remove("다");
		System.out.println(al.toString());

		// 3. 추가 (2번위치에 "다" 추가)
		al.add(2, "다");
		System.out.println(al.toString());

		// 4.다른 list를 현재 list에 추가 (al끝에 al2를 추가)
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("라");
		al2.add("마");
		al.addAll(al2);
		System.out.println(al.toString());

		// 5. 다른 list를 현재 list 2번째 위치에 추가 (al의 1번부터 al3추가)
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("바");
		al3.add("사");
		al.addAll(5, al3);
		System.out.println(al.toString());
		// 6. 변경 (2번째 나 -> 강 변경)
		al.set(1, "강");
		System.out.println(al.toString());

		// 7. 삭제 (가 를 삭제 index를 사용해서 삭제)
		al.remove(0);
		System.out.println(al.toString());

		// 8. 삭제 (카를 제거 Object 사용)
		al.remove("강");
		System.out.println(al.toString());

		// 9. 모두삭제
		al.clear();
		System.out.println(al.toString());

		// 10. list의 내용 유무 확인
		System.out.println(al.isEmpty());

		// 11. 사이즈 체크
		System.out.println(al.size());

		// 12. list에 데이터를 추가, 반복문을 사용해 데이터 출력
		al.add("가");
		al.add("나");
		al.add("다");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("%d = %s\n", i, al.get(i));
		}
		System.out.println();

		// 13. list를 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("%s\n", Arrays.toString(objArr));

		// 14. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[]으로 받는다
		String[] strArr = al.toArray(new String[0]);
		System.out.println(Arrays.toString(strArr));

		// 15. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[5]으로 받는다
		String[] strArr2 = al.toArray(new String[5]);
		System.out.println(Arrays.toString(strArr2));

		// 16. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능
		String[] strArr3 = new String[] { "가", "나", "다" };
		List<String> al4 = Arrays.asList(strArr3);
		System.out.println(al4.toString());

		// 17. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능 => 모든것을 가능하게 하도록 할 때
		String[] strArr4 = new String[] { "가", "나", "다" };
		List<String> al5 = new ArrayList<String>(Arrays.asList(strArr4));
		al5.add("가가");
		System.out.println(al5);

		// 18. List내용중에 원하는 객체가 있는지 체크하는 함수
		// contians(Object obj)
		System.out.printf("[가, 나, 다, 가가]contains(바): %s \n", al5.contains("바"));
		System.out.printf("[가, 나, 다, 가가]contains(가): %s \n", al5.contains("가"));

	}
}
