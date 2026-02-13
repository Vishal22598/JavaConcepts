package abstraction;

public class Square implements Shape{
	private double s;
	
	public Square() {}
	public Square(double s) {
		this.s = s;
	}
	
	@Override
	public void area() {
		System.out.println("area: " + (s*s));
	}

	@Override
	public void perimeter() {
		System.out.println("peri: " + 4 * s);
	}

	public void printS() {
		System.out.println("side: " + s);
	}
}
