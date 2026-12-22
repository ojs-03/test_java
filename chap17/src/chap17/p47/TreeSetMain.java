package chap17.p47;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetMain {
	public static void main(String[] args) {
		// 1. add 삽입 Set 생성 추가 삽입할때 Comparable<Student>
		TreeSet<Student> ts = new TreeSet<Student>();
		for (int i = 0; i < 50; i++) {
			int index = (int) (Math.random() * (99 - 1 + 1) + 1);
			ts.add(new Student(index, "길동"));
		}
		System.out.printf("\nTreeSet toString : %s \n", ts.toString());

		// 2. first() 정렬에서 가장 처음객체 리턴
		System.out.printf("ts.first():%s \n", ts.first());

		// 3. last() 정렬에서 가장 마지막객체 리턴
		System.out.printf("ts.last():%s \n", ts.last());

		// 4. lower(E) 정렬에서 E객체 보다 작은객체중 가장 큰 객체 리턴
		System.out.printf("ts.lower(new Student(50, 길동)):\n%s \n", ts.lower(new Student(50, "길동")));

		// 5. higher(E) 정렬에서 E객체보다 큰 객체중 가장 작은 객체 리턴
		System.out.printf("ts.higher(new Student(50, 길동)):\n%s \n", ts.higher(new Student(50, "길동")));

		// 6. floor(E) 정렬에서 E객체보다 작은객체중 같거나 가장 큰 객체 리턴
		System.out.printf("ts.floor(new Student(50, 길동)):\n%s \n", ts.floor(new Student(50, "길동")));

		// 7. ceiling(E) 정렬에서 E객체보다 큰 객체중 같거나 가장 작은 객체 리턴
		System.out.printf("ts.ceiling(new Student(50, 길동)):\n%s \n", ts.ceiling(new Student(50, "길동")));

		// 8. pollfirst() 정렬에서 가장 처음객체를 빼서 가져온다
		System.out.printf("TreeSet size = %d\n", ts.size());
		Student stu = ts.pollFirst();
		System.out.printf("ts.pollFirst():%s \n", stu);
		System.out.printf("TreeSet size = %d\n", ts.size());

		System.out.println();

		// 9. pollLast() 정렬에서 가장 마지막객체를 빼서 가져온다
		System.out.printf("TreeSet size = %d\n", ts.size());
		Student stu2 = ts.pollLast();
		System.out.printf("ts.pollLast():%s \n", stu2);
		System.out.printf("TreeSet size = %d\n", ts.size());

		// 10. HeadSet(E) : 정렬에서 E객체 중심으로 처음객체 ~ E객체 미만까지 리턴
		// 작은값 <= x < E // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		SortedSet<Student> sortSet = ts.headSet(new Student(50, "길동"));
		System.out.printf("ts.headSet(new Student(50, 길동) :\n %s \n", sortSet);

		// 11. HeadSet(E,true) : 정렬에서 E객체 중심으로 처음객체 ~ E객체이하까지 리턴
		// 작은값 <= x < E // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		NavigableSet<Student> navigableSet = ts.headSet(new Student(50, "길동"), true);
		System.out.printf("ts.headSet(new Student(50, 길동),true :\n %s \n", navigableSet.toString());

		// 12. tailSet(E) : 정렬에서 E객체 중심으로 E객체부터 ~ 마지막객체 리턴
		// E <= x <= 큰값 // ※ pollLast로 마지막 객체를 빼서 가져옴
		SortedSet<Student> tailSet = ts.tailSet(new Student(50, "길동"));
		System.out.printf("ts.tailSet(new Student(50, 길동) :\n %s \n", tailSet.toString());

		// 13. tailSet(E,false) : 정렬에서 E객체 중심으로 E객체 초과부터 ~ 마지막객체 리턴
		// E < x <= 큰값 // ※ pollfirst로 첫번째 객체를 빼서 가져옴
		SortedSet<Student> tailSet2 = ts.tailSet(new Student(50, "길동"), false);
		System.out.printf("ts.tailSet(new Student(50, 길동),true :\n %s \n", tailSet2.toString());

		// 14. SortedSet<E> = subSet(E fromElement, E toElement)
		// from <= x < to
		SortedSet<Student> subSet = ts.subSet(new Student(10, "길동"), new Student(50, "길동"));
		System.out.printf("ts.subSet(new Student(10, 길동), new Student(50, 길동)); :\n %s \n", subSet.toString());

		// 15. SortedSet<E> = subSet(E fromElement, boolean fromInclusive, E toElement ,
		// boolean fromInclusive)
		// from < x <= to
		NavigableSet<Student> subSet2 = ts.subSet(new Student(10, "길동"), false, new Student(50, "길동"), true);
		System.out.printf("ts.subSet(new Student(10, 길동),false, new Student(50, 길동),true); :\n %s \n", subSet2.toString());

		// 16. NavigableSet<Student> descendingSet = ts.descendingSet()
		// 현재 정렬을 반대로 정렬 // 내림차 <-> 오름차 
		NavigableSet<Student> descendingSet = ts.descendingSet();
		System.out.printf("ts.descendingSet() :\n %s \n", descendingSet);

		
	}
}
