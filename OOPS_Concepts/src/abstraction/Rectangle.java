package abstraction;

public class Rectangle implements Shape{
	private double l;
	private double b;
	
	public Rectangle() {}
	public Rectangle(double l, double b){
		this.l =l;
		this.b = b;
	}
	
	@Override
	public void area() {
		System.out.println("area: " + l * b);
	}

	@Override
	public void perimeter() {
		System.out.println("perimeter: " + 2*(l+b));
	}
	
	public void printLB() {
		System.out.println("l: " + this.l + ", b: " + this.b);
	}

}
