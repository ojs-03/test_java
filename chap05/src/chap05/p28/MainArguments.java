package chap05.p28;

public class MainArguments {

	public static void main(String[] args) {
		String str = "홍길동";
		// TODO Auto-generated method stub
		if (args.length == 0) {
			System.out.println("출력할 내용 X");
			return;
		}
		
		for (int i = 0; i < args.length; i++) {
			System.out.printf("args[%d] = %s\n", i,args[i]);
		}
		
		System.out.println(args.length);
		
	}

}
