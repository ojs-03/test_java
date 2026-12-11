package exampleTest.chap01;

public class Squre {

	private double width;
	private double height;

	public Squre() {
		this(0.0, 0.0);
	}

	public Squre(double width, double height) {
		super();
		this.width = width;
		this.height = height;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double area() {
		return width * height;
	}

	public double all() {
		return (width * height) * 2;
	}

	@Override
	public String toString() {
		String strData = String.format("area = %.2f , all = %.2f", area(), all());
		return "Exam03 [width=" + width + ", height=" + height + "," + strData + "]";
	}

}
