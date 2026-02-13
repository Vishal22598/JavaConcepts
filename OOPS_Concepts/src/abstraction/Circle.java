package abstraction;

public class Circle implements Shape{
	private double r;
	
	public Circle() {}
	public Circle(double r) {
		this.r = r;
	}
	@Override
	public void area() {
		System.out.println("area: " + (3.14 * r * r));
	}

	@Override
	public void perimeter() {
		System.out.println("peri: " + (2 * 3.14 * r));
	}
	
	public void printR() {
		System.out.println("rad: " + r);
	}

}
