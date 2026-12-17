package chap16.p08;

public class DoubleGenericMain {

	public static void main(String[] args) {
		Generic2 gt = new Generic2();
		gt.setObj1(new String("겨울"));
		gt.setObj2(new Integer(10));

		String str = (String) gt.getObj1();
		Integer i = (Integer) gt.getObj2();

		// Generic 클래스 타입
		Generic3<String, Integer> gt2 = new Generic3<>();
		gt2.setT(new String("겨울"));
		gt2.setS(new Integer(10));

		String str2 = gt2.getT();
		Integer i2 = gt2.getS();

		System.out.println("The end");

	}

}
