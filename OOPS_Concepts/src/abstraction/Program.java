package abstraction;

public class Program {
	
	public static void main(String[] args) {
		callAP(new Rectangle(4,6));
		callAP(new Square(10));
		callAP(new Circle(5));
	}
	
	static void callAP(Shape s) {
		s.perimeter();
		s.area();
		
		// Below is valid code
		if(s instanceof Rectangle)
			((Rectangle)s).printLB();
		else if(s instanceof Square)
			((Square)s).printS();
		else if(s instanceof Circle)
			((Circle)s).printR();
		
		System.out.println();
		
	}
	static void callAP1(Shape s) {
		s.perimeter();
		s.area();
		
		// implement down casting to invoke subclass specific method
//		((Rectangle)s).printLB();  
//		((Square)s).printS();	//CCE
//		((Circle)s).printR();
		
		// when we write a method with super class parameter type, we should not down cast super class reference directly into subclass type
		// because we cannot guarantee the coming subclass object at runtime
		
		// If user passes other subclass object then it leads to RE: CCE because subclasses are not compatible with each other.
		// To solve CCE always we must use "instanceof" operator (keyword) to verify object type like as below
	}
	
	public static void main2(String[] args) {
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
		
		// Still we have one more code design issue i.e. in above lines of code the method invocation statements are repeated for all three objects
		// To avoid this redundancy we must write separate method with super class parameter type
		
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
