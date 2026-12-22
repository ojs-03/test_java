package chap17.p80;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

import chap17.p47.Student;

public class TreeMapMain {

	public static void main(String[] args) {
		// 1. add 삽입 Set 생성 추가 삽입할때 Comparable<Student>
		TreeMap<Student, Integer> tm = new TreeMap<Student, Integer>();
		for (int i = 0; i < 50; i++) {
			int index = (int) (Math.random() * (99 - 1 + 1) + 1);
			tm.put(new Student(index, "길동" + i), (int) (Math.random() * (100 - 20 + 1) + 20));
		}
		System.out.printf("TreeMap toString : %s \n", tm.toString());
		System.out.printf("tm.size():%s\n", tm.size());

		// 2. firstKey() 정렬에서 가장 처음객체 리턴
		System.out.printf("tm.firstKey():%s \n", tm.firstKey());

		// 3. lastKey() 정렬에서 가장 마지막객체 리턴
		System.out.printf("tm.lastKey():%s \n", tm.lastKey());

		// 4. lowerKey(E) 정렬에서 E객체 보다 작은객체중 가장 큰 객체 리턴
		System.out.printf("tm.lowerKey(new Student(50,길동))->%s \n", tm.lowerKey(new Student(50, "길동")));

		// 5. higherKey(E) 정렬에서 E객체보다 큰 객체중 가장 작은 객체 리턴
		System.out.printf("tm.higherkey(new Student(50, 길동))->%s \n", tm.higherKey(new Student(50, "길동")));

		// 6. floorKey(E) 정렬에서 E객체보다 작은객체중 같거나 가장 큰 객체 리턴
		System.out.printf("tm.floorKey(new Student(50, 길동))->%s \n", tm.floorKey(new Student(50, "길동")));

		// 7. ceilingKey(E) 정렬에서 E객체보다 큰 객체중 같거나 가장 작은 객체 리턴
		System.out.printf("tm.ceilingKey(new Student(50, 길동))->%s \n", tm.ceilingKey(new Student(50, "길동")));

		// 8. pollfirstEntry() 정렬에서 가장 처음객체를 빼서 가져온다
		System.out.printf("TreeMap size = %d\n", tm.size());
		Map.Entry<Student, Integer> entry = tm.pollFirstEntry();
		System.out.printf("ts.pollFirstEntry():%s \n", entry);
		System.out.printf("TreeMap size = %d\n", tm.size());

		System.out.println();

		// 9. pollLastEntry() 정렬에서 가장 마지막객체를 빼서 가져온다
		System.out.printf("TreeMap size = %d\n", tm.size());
		Map.Entry<Student, Integer> entry2 = tm.pollLastEntry();
		System.out.printf("tm.pollLastEntry():%s \n", entry2);
		System.out.printf("TreeMap size = %d\n", tm.size());

		// 10. HeadMap(E) : 정렬에서 E객체 중심으로 처음객체 ~ E객체 미만까지 리턴
		// 작은값 <= x < E // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		SortedMap<Student, Integer> sortMap = tm.headMap(new Student(50, "길동"));
		System.out.printf("tm.headMap(new Student(50, 길동) :\n %s \n", sortMap);

		// 11. HeadMap(E,true) : 정렬에서 E객체 중심으로 처음객체 ~ E객체이하까지 리턴
		// 작은값 <= x < E // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		NavigableMap<Student, Integer> navigableMap = tm.headMap(new Student(50, "길동"), true);
		System.out.printf("tm.headMap(new Student(50, 길동),true :\n %s \n", navigableMap.toString());

		// 12. tailMap(E) : 정렬에서 E객체 중심으로 E객체부터 ~ 마지막객체 리턴
		// E <= x <= 큰값 // ※ pollLast로 마지막 객체를 빼서 가져옴
		SortedMap<Student, Integer> tailMap = tm.tailMap(new Student(50, "길동"));
		System.out.printf("tm.tailMap(new Student(50, 길동) :\n %s \n", tailMap.toString());

		// 13. tailMap(E,false) : 정렬에서 E객체 중심으로 E객체 초과부터 ~ 마지막객체 리턴
		// E < x <= 큰값 // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		SortedMap<Student, Integer> tailMap2 = tm.tailMap(new Student(50, "길동"), false);
		System.out.printf("ts.tailMap2(new Student(50, 길동),false :\n %s \n", tailMap2.toString());

		// 14. SortedMap<K,V> = subMap(E fromElement, E toElement)
		// from <= x < to
		SortedMap<Student, Integer> subMap = tm.subMap(new Student(10, "길동"), new Student(50, "길동"));
		System.out.printf("tm.subMap(new Student(10, 길동), new Student(50, 길동)); :\n %s \n", subMap.toString());

		// 15. SortedMap<K,V> = subMap(E fromElement, boolean fromInclusive, E toElement
		// ,
		// boolean fromInclusive)
		// from < x <= to
		NavigableMap<Student, Integer> subMap2 = tm.subMap(new Student(10, "길동"), false, new Student(50, "길동"), true);
		System.out.printf("tm.subMap(new Student(10, 길동),false, new Student(50, 길동),true); :\n %s \n", subMap2.toString());

		// 16. NavigableKeySet<Student> descendingKeySet = ts.descendingKeySet()
		// 현재 정렬을 반대로 정렬 // 내림차 <-> 오름차
		NavigableSet<Student> descendingKeySet = tm.descendingKeySet();
		System.out.printf("ts.descendingKeySet() :\n %s \n", descendingKeySet);

		// 16. NavigableMap<K,V> descendingMap = ts.descendingMap()
		// 현재 정렬을 반대로 정렬 // 내림차 <-> 오름차
		NavigableMap<Student, Integer> descendingMap = tm.descendingMap();
		System.out.printf("ts.descendingMap() :\n %s \n", descendingMap);

	}

}
