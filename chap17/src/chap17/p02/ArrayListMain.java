package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain {

	public static void main(String[] args) {
		// List(ArrayList, LinkedList, Vector)
		// ArrayList 생성 -> 가, 나, 다, 라, 마, 바, 사
		ArrayList<String> al = new ArrayList<String>();
		// 1.삽입
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("list size : %d \n", al.size());
		System.out.printf("list toString : %s \n", al.toString());

		// 2. 제거 (다, 마 제거)
		al.remove("다");
		al.remove("마");
		System.out.printf("list size : %d \n", al.size());
		System.out.printf("al.remove(다,마) =>  %s \n", al.toString());

		// 3. 추가 (2번위치에 "차" 추가)
		al.add(2, "차");
		System.out.printf("al.add(2,차) =>   %s \n", al.toString());

		// 4.다른 list를 현재 list에 추가 (al끝에 al2를 추가)
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2) =>  %s \n", al.toString());

		// 5. 다른 list를 현재 list 2번째 위치에 추가 (al의 1번부터 al3추가)
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(1, al3);
		System.out.printf("al.addAll(1, al3) =>  %s \n", al.toString());

		// 6. 변경 (2번째 파 -> 아 변경)
		al.set(1, "아");
		System.out.printf("al.set(1, 아) =>  %s \n", al.toString());

		// 7. 삭제 (아 를 삭제 index를 사용해서 삭제)
		al.remove(1);
		System.out.printf("al.remove(1) =>  %s \n", al.toString());

		// 8. 삭제 (카를 제거 Object 사용)
		al.remove("카");
		System.out.printf("al.remove(카) =>  %s \n", al.toString());

		// 9. 모두삭제
		al.clear();
		System.out.printf("al.clear(); =>  %s \n", al.toString());

		// 10. list의 내용 유무 확인
		System.out.printf("al.isEmpty(); =>  %b \n", al.isEmpty());

		// 11. 사이즈 체크
		System.out.printf("al.size(); =>  %d \n", al.size());

		// 12. list에 데이터를 추가, 반복문을 사용해 데이터 출력
		al.add("가");
		al.add("나");
		al.add("다");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("%-4s", al.get(i));
		}

		System.out.println();

		// 13. list를 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr = al.toArray() => %s\n", Arrays.toString(objArr));

		// 14. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[]으로 받는다
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("String[] str = al.toArray(new String[0]) => %s\n", Arrays.toString(strArr));

		// 15. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[10]으로 받는다
		String[] strArr2 = al.toArray(new String[5]);
		System.out.printf("String[] str = al.toArray(new String[5]) => %s\n", Arrays.toString(strArr2));

		// 16. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능
		String[] strArr3 = new String[] { "다", "라", "바" };
		List<String> al4 = Arrays.asList(strArr3);
		System.out.printf("List<String> al4 = Arrays.asList(strArr3) => %s\n", al4.toString());
		// al4.add("아"); 추가 X
		// al4.remove("다"); 제거 X
		al4.set(0, "가"); // 수정 O
		System.out.printf("al4.set(0, 가) => %s\n", al4.toString());

		// 17. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능 => 모든것을 가능하게 하도록 할 때
		String[] strArr4 = new String[] { "테", "스", "트" };
		ArrayList<String> al5 = new ArrayList<String>(Arrays.asList(strArr4));
		al5.add("성공");
		al5.remove(0);
		System.out.printf("al5.add(),al5.remove() => %s\n", al5.toString());
		

	}

}
