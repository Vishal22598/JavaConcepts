package test;
class Parent{
	public static void m() {
		System.out.println("P m()");
	}
}
class Child extends Parent{
	public static void m() {
		System.out.println("C m()");
	}
}
public class Test {
	public static void main(String[] args) {
		System.out.println();
		new Child().m();
	}
}
