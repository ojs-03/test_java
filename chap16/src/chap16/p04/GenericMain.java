package chap16.p04;

public class GenericMain {

	public static void main(String[] args) {
		// Goods1 객체생성
		Apple apple = new Apple();
		
		Goods1 goods1 = new Goods1(apple);
		goods1.setApple(apple);
		Apple apple2 = goods1.getApple();
		
		
		// Goods2 객체생성
		Pencil pencil = new Pencil();
		
		Goods2 goods2 = new Goods2(pencil);
		goods2.setPencil(pencil);
		Pencil pencil2 = goods2.getPencil();
		
		
		// Goods 에 Apple, Pencil 등록
		Goods goods = new Goods(apple);
		goods.setObject(apple);
		Apple apple3 = (Apple)goods.getObject();
		
		Goods goods3 = new Goods(pencil);
		goods3.setObject(pencil);
		Pencil pencli3 = (Pencil)goods3.getObject();
		
		// 모든 클래스를 만들지 않고 Object 멤버변수로 하게되면, 한개만 생성하면 됨
		// 문제점: 다운캐스팅, 해당클래스가 아니면 ClassCastException 발생
	}

}
