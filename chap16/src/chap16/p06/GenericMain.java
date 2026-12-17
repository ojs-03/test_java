package chap16.p06;

public class GenericMain {

	public static void main(String[] args) {
		// Goods1 객체생성
		Apple apple = new Apple();
		Pencil pencil = new Pencil();
		
		// Goods 에 Apple, Pencil 등록
		Goods<Apple> goods = new Goods<Apple>(apple);
		goods.setT(apple);
		Apple apple3 = goods.getT();
		
		Goods<Pencil> goods3 = new Goods<Pencil>(pencil);
		goods3.setT(pencil);
		Pencil pencli3 = goods3.getT();
		
		// 모든 클래스를 만들지 않고 Object 멤버변수로 하게되면, 한개만 생성하면 됨
		// 문제점: 다운캐스팅, 해당클래스가 아니면 ClassCastException 발생
		// Object 대신 generic 다운캐스팅, ClassCastException 발생 안함
		Goods<String> goods4 = new Goods<String>("Q");
		goods4.setT(new String("A"));
		String str = goods4.getT();
	
	
	}

}
