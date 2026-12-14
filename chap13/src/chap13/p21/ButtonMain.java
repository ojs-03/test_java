package chap13.p21;

public class ButtonMain {

	public static void main(String[] args) {
		// button 객체 생성, click() 실행
		Button button = new Button(null);
		
		Button.OnClickListener b = new Button.OnClickListener() {
			
			@Override
			public void onClick() {
				System.out.printf("오버라이딩된 onclick() 함수");
				
			}
		};
		
		button.setOcl(new Button.OnClickListener() {
			
			@Override
			public void onClick() {
				System.out.printf("오버라이딩된 onclick() 함수2");
			}
		});
		//button.setOcl(b);
		button.click();
		
	}

}
