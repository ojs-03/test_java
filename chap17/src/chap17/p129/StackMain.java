package chap17.p129;

import java.util.Stack;

public class StackMain {

	public static void main(String[] args) {
		// Stack collection framework
		Stack<Student> s = new Stack<Student>();
		// 1. 객체 추가 push(E)
		s.push(new Student(1, "홍길동"));
		s.push(new Student(2, "김길동"));
		s.push(new Student(3, "이길동"));
		s.push(new Student(4, "행길동"));
		System.out.printf("Stack<Student> s : %s\n", s.toString());
		
		//2. 객체 최상위것을 본다 peek()
		Student stu = s.peek();
		System.out.printf("s.peek() : %s\n", stu);
		System.out.printf("s.size() : %s\n", s.size());
		
		//3. 검색 search()
		System.out.printf("s.search(new Student(2,김길동)) : %d\n", s.search(new Student(2, "김길동")));
		
		//4. 제일위에 있는것을 제거 pop()
		System.out.printf("s.pop() : %s\n", s.pop());
		System.out.printf("s.size() : %s\n", s.size());
		System.out.printf("Stack<Student> s : %s\n", s.toString());
		
		//5. 스택에 객체가 있는지 체크 empty()
		System.out.printf("s.empty() : %b\n", s.empty());
		
		
		
		
	}

}
