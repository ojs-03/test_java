package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain2 {

	public static void main(String[] args) {
		// List(ArrayList, LinkedList, Vector)
		// ArrayList 생성 -> 가, 나, 다, 라, 마, 바, 사
		ArrayList<String> al = new ArrayList<String>();
		// 1.삽입
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		System.out.println(al.toString());
		
		// 2. 제거 (다, 마 제거)
		al.remove("가");
		System.out.println(al.toString());
		
		// 3. 추가 (2번위치에 "차" 추가)
		al.add(0, "가");
		System.out.println(al.toString());
		
		// 4.다른 list를 현재 list에 추가 (al끝에 al2를 추가)
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("마");
		al2.add("바");
		al.addAll(4, al2);
		System.out.println(al.toString());
		
		// 5. 다른 list를 현재 list 2번째 위치에 추가 (al의 1번부터 al3추가)
		al.add(0, "한글");
		System.out.println(al.toString());
		
		// 6. 변경 (2번째 파 -> 아 변경)
		al.set(0, "한");
		System.out.println(al.toString());
		
		// 7. 삭제 (아 를 삭제 index를 사용해서 삭제)
		al.remove(0);
		System.out.println(al.toString());
		
		// 8. 삭제 (카를 제거 Object 사용)
		al.remove("가");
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
		al.add("라");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("al.get%d = %s \n",i,al.get(i));
		}
		// 13. list를 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr = al.toArray(); = %s\n",Arrays.toString(objArr));
			
		// 14. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[]으로 받는다
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("String[] strArr = al.toArray(new String[0]) = %s\n",Arrays.toString(strArr));
		
		// 15. list를 배열로 변경, 배열 내용 출력 Object[] 아닌 해당되는 String[5]으로 받는다
		String[] strArr2 = al.toArray(new String[5]);
		System.out.printf("String[] strArr2 = al.toArray(new String[5]) = %s\n",Arrays.toString(strArr2));

		// 16. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능
		String[] strArr3 = new String[] {"가","나","다"};
		List<String> al4 = Arrays.asList(strArr3);
		System.out.println(al4.toString());
		
		// 17. 배열을 list로 변경, list 내용 출력
		// ★★주의★★ : 삭제, 추가 안됨 / 수정은 가능 => 모든것을 가능하게 하도록 할 때
		String[] strArr4 = new String[] {"가","나","다"};
		ArrayList<String> al5 = new ArrayList<String>(Arrays.asList(strArr4));
		System.out.println(al5);
	}

}
