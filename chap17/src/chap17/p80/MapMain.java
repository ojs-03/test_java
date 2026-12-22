package chap17.p80;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import chap17.p47.Student;

public class MapMain {

	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : 가, 나, 다, 라, 마, 바, 사, 다
		Map<Integer, String> map = new HashMap<Integer, String>();
		// map.put(new Integer(1), new String("가나다"));
		map.put(1, "가나다");
		map.put(2, "나다라");
		map.put(3, "다라마");
		System.out.printf("Map toString : %s \n", map.toString());

		// 2.다른 리스트를 현재 리스트 추가
		// {1=가나다, 2=나다라, 3=다라마} + {4=라마바, 5=마바사} => {1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사}
		Map<Integer, String> map2 = new HashMap<Integer, String>();
		map2.put(4, "라마바");
		map2.put(5, "마바사");
		map.putAll(map2);
		System.out.printf("map.putAll(map2) : %s \n", map.toString());

		// 3. 변경 {1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사} 2번째 2=나다라 -> 2=사자차 변경
		map.replace(2, "사자차"); // 같은 키값의 벨류값 변경
		System.out.printf("map.replace(2,사자차) : %s \n", map.toString());

		// 4. 변경 {1=가나다, 2=사자차, 3=다라마, 4=라마바, 5=마바사} 2번째 2=사자차 -> 2=자차아 변경
		map.replace(2, "사자차", "자차아"); // 키값과 벨류값이 같아야 변경
		System.out.printf("map.replace(2,사자차) : %s \n", map.toString());

		// 5. 선택 내용 가져온다 {1=가나다, 2=자차아, 3=다라마, 4=라마바, 5=마바사} -> key 3 가져
		String value = map.get(3);
		System.out.printf("String value = map.get(3) : %s \n", value);

		// 6. 선택내용 반복문으로 출력
		// 1) key -> keySet으로 가져와서 Set으로 변경
		Set<Integer> set = map.keySet();
		// 2) 향상된 for 사용해 출력
		for (Integer key : set) {
			String value2 = map.get(key);
			System.out.printf("{%d = %s}  ", key, value2);
		}
		System.out.println();

		// 7. contiansKey(K) 체크하는 함수, containsValue(V)
		// {1 = 가나다, 2 = 자차아, 3 = 다라마, 4 = 라마바, 5 = 마바사} key객체 3 존재하는지, value객체가 다라마
		System.out.printf("map.containsKey(3) : %b \n", map.containsKey(3));
		System.out.printf("map.containsValue(마바사) : %b \n", map.containsValue("마바사"));

		// 8. Map<K,V> -> key객체를 keySet() 활용해 Set으로 변경
		Set<Integer> set2 = map.keySet();
		System.out.printf("Set<Integer> set2 = map.keySet() : %s\n", set2.toString());

		// 9. Map<K,V> -> key객체를 keySet() 활용해 Set으로 변경
		Set<Map.Entry<Integer, String>> set3 = map.entrySet();
		System.out.printf("Set<Map.Entry<Integer, String>> set3 = map.entrySet(); : %s\n", set3.toString());

		// 10. 사이즈체크
		System.out.printf("map.size(): %d \n", map.size());

		// 11. 제거 {1 = 가나다, 2 = 자차아, 3 = 다라마, 4 = 라마바, 5 = 마바사} ket 객체 2제거
		map.remove(2);
		System.out.printf("map.remove(2);: %s \n", map.toString());

		// 12. 제거 {1 = 가나다, 3 = 다라마, 4 = 라마바, 5 = 마바사} ket 객체 3 = 다라마 제거
		map.remove(3, "다라마");
		System.out.printf("map.remove(3,다라마): %s \n", map.toString());

		// 13. 전체제거
		map.clear();
		System.out.printf("map.clear(): %s \n", map.toString());

		// 14. 내용이 하나도 없나요?
		System.out.printf("map.isEmpty(): %b \n", map.isEmpty());

		// 15. Map<K,V> -> keySet() -> Set<k> -> toArray() -> Integer[]
		// 1) KeySet 이용해 Set으로 변경
		map.put(1, "가나다");
		map.put(2, "나다라");
		map.put(3, "다라마");
		Set<Integer> set5 = map.keySet();
		// 2) set에서 toArray를 사용해 (new Integer[0])로 변경
		Integer[] intArray = set5.toArray(new Integer[0]);
		// 3)배열을 출력
		System.out.printf("Arrays.toString(intArray): %s \n", Arrays.toString(intArray));
		// 4)K객체를 이용해 V값 출력
		for (int i = 0; i < intArray.length; i++) {
			Integer key = intArray[i];
			String value4 = map.get(key);
			System.out.printf("{%d = %s}", key, value4);
		}

		System.out.printf("set3 toString : %s \n", set3.toString());

	}

}
