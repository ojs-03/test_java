package chap17.p136;

import java.util.LinkedList;
import java.util.Queue;

public class QueueMain {

	public static void main(String[] args) {
		// Queue 생성
		Queue<Student> q = new LinkedList<Student>();

		// 2. 선택해서 보는것 : peek(), element()->예외처리 없음
		System.out.printf("q.peek(): %s\n", q.peek());
		// System.out.printf("q.element(): %s",q.element());

		// 3. 입력 add(Student), offer(Student)->예외처리 없음
		q.add(new Student(1, "홍길동"));
		q.add(new Student(2, "힝길동"));
		q.add(new Student(3, "이길동"));
		System.out.printf("Queue<Student>: %s\n", q.toString());

		// 2-1. 선택해서 보는것 : peek(), element()->예외처리 없음
		System.out.printf("q.peek(): %s\n", q.peek());
		System.out.printf("q.element(): %s\n", q.element());

		//4. 제거 poll(), remove()->예외처리 없음
		System.out.printf("q.remove(): %s\n", q.remove());
		System.out.printf("q.remove(): %s\n", q.remove());
		System.out.printf("q.remove(): %s\n", q.remove());
		//System.out.printf("q.remove(): %s\n", q.remove()); -> 예외 발생
		System.out.printf("q.poll(): %s\n", q.poll());
		
		
	}

}
