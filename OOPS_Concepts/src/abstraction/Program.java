package abstraction;

public class Program {
	
	public static void main(String[] args) {
		Shape s = new Rectangle(2,4);
		s.area();
		s.perimeter();
		((Rectangle)s).printLB();
		
		s = new Square(5);
		s.area();
		s.perimeter();
		((Square)s).printS();
		
		s = new Circle(10);
		s.area();
		s.perimeter();
		((Circle)s).printR();
	}
	
	public static void main1(String[] args) {
		Rectangle r = new Rectangle(5,10);
		r.area();
		r.perimeter();
		r.printLB();
		
		Square s = new Square(10);
		s.area();
		s.perimeter();
		s.printS();
		
		Circle c = new Circle(10);
		c.area();
		c.perimeter();
		c.printR();
		
		// design problem: above 3 objects referenced objects so they are not eligible for garbage collection automatically.
		// we must write extra code to make them eligible for gc as below
		r = null;
		s = null;
		c = null;
	}
}
