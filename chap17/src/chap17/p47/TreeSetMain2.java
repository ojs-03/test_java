package chap17.p47;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetMain2 {
	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : 가, 나, 다, 라, 마, 바, 사, 다
		Set<Student> al = new TreeSet<Student>();
		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
		System.out.printf("TreeSet<Student>() : %s \n", al.toString());

		// 2.제거 [가, 나, 다, 라, 마, 바, 사] 다, 마 제거한다.
		al.remove(new Student(2, "나"));
		System.out.printf("al.remove(new Student(2, 나)):\n %s \n", al.toString());

		// 3.추가 [가, 나, 라, 바, 사] "라"위치에 "차"추가 => set 인덱스없기때문에 안됨.
		// al.add(2, "차");
		al.add(new Student(2, "나"));
		al.add(new Student(5, "라"));
		al.add(new Student(0, "가"));
		System.out.printf("al.add(new Student(n,n)):\n %s \n", al.toString());

		// 4.다른 리스트를 현재 리스트 추가
		// [[0,가], [1,가], [2,나], [3,다], [4,라], [5,라]] + [[6,카],[7,타]]
		Set<Student> al2 = new LinkedHashSet<Student>();
		al2.add(new Student(6, "카"));
		al2.add(new Student(7, "타"));
		al.addAll(al2);
		System.out.printf("al2.add(new Student(6&7,카&타)):\n %s \n", al.toString());

		// 5. 모두삭제
		// [ ]
		al.clear();
		System.out.printf("al.clear() : %s \n", al.toString());

		// 6. 내용이 하나도 없나요?
		System.out.printf("al.isempty() : %b \n", al.isEmpty());

		// 7. 사이즈을 체크한다.
		System.out.printf("al.size() : %d \n", al.size());

		// 8. 향상된 for문을 활용해서 가져온다. => for each문
		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
		for (Student stu : al) {
			System.out.printf("%s", stu.toString());
		}
		System.out.println();

		// 9. 향상된 for문을 활용해서 가져온다. => for each문
		// 향상된 for문이 등장하기 전 사용한 방법

		// 1) HashSet => Interator<T> 변경
		Iterator<Student> iterator = al.iterator();
		// 2) 반복문 활용해서 출력한다.
		while (iterator.hasNext() == true) {
			Student stu = (Student) iterator.next();
			System.out.printf("%s", stu);
		}
		System.out.println();

		// 10. TreeSet을 배열로 만들고 배열내용을 출력한다.
		// [가, 나, 다]
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr = al.toArray() :\n %s \n", Arrays.toString(objArr));

		// 11. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 Student[] 받는다.
		Student[] stuArr = al.toArray(new Student[0]);
		System.out.printf("Student[] stuArr = al.toArray(new Student[0]) :\n %s \n", Arrays.toString(stuArr));
		System.out.printf("stuArr.length = %d", stuArr.length);
		// 배열 생성 안됨

		// 1) 배열 수정
		stuArr[3] = new Student(5, "마");
		stuArr[1].setName("강");
		System.out.printf("Sutdent[] stuArr = al.toArray() :\n %s \n", Arrays.toString(stuArr));

		// 2) 반복문으로 출력
		for (Student student : stuArr) {
			System.out.printf("%s", student.toString());
		}
		System.out.println();

		stuArr[1] = null;
		for (int i = 0; i < stuArr.length; i++) {
			if (stuArr[i] == null) {
				System.out.printf("[null]");
			} else {
				System.out.printf("%s", stuArr[i].toString());
			}
		}
		System.out.println();

		// 12. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다.
		Student[] stuArr2 = al.toArray(new Student[5]);
		System.out.printf("Student[] stuArr2 = al.toArray(new Student[5]) :\n %s \n", Arrays.toString(stuArr2));

		// 16 배열을 TreeSet변경한다.
		// Student[] stuArr2 : [[1,가], [2,강], [3,다], [4,라], null]

		Set<Student> al3 = new TreeSet<Student>();
		for (Student student : stuArr2) {
			if (student == null) {
				continue;
			}
			al3.add(student);
		}
		System.out.printf("new TreeSet<Student>(Arrays.asList(stuArr2)) :\n %s \n", al3.toString());
		al3.add(new Student(5, "사"));
		al3.remove(new Student(4, "라"));
		System.out.printf("al5.add(5,사) al5.remove(4,라) \n:%s\n", al3.toString());

		// 14. set내용중에 원하는 객체가 있는지 체크하는 함수
		// al3[[1,가], [2,강], [3,다], [5,사]]

		System.out.printf("al3[[1,가], [2,강], [3,다], [5,사]]= al3.contains(new Student(2,바))\n %s \n",
		    al3.contains(new Student(2, "바")));
		System.out.printf("al3[[1,가], [2,강], [3,다], [5,사]]= al3.contains(new Student(6,자))\n %s \n",
		    al3.contains(new Student(6, "자")));

//		// 18. new String("가"), new String("나"), new String("다") 추가
//		Set<String> set2 = new LinkedHashSet<String>();
//		set2.add("가");
//		set2.add("나");
//		set2.add("다");
//		set2.add("가");
//		System.out.printf("set2 toString : %s \n", set2.toString());
//
//		Set<Student> set3 = new LinkedHashSet<Student>();
//		set3.add(new Student(1, "홍길동"));
//		set3.add(new Student(2, "기길동"));
//		set3.add(new Student(3, "리길동"));
//		set3.add(new Student(1, "홍길동"));
//		System.out.printf("set3 toString : %s \n", set3.toString());
	}
}
