package javademos;

@FunctionalInterface
interface Mathematics {
	// int add(int a, int b);
	int substract(int a, int b);
}
/*
 * 
 * class MathsImpl implements Mathematics { public int add(int a, int b){ return
 * a+b; } }
 */

@FunctionalInterface
interface Tester {
	int test(int a, int b);

	default void display() {
		System.out.println("Display method in Tester interface");
	}

	static void show() {
		System.out.println("Static Method Show in Tester interface");
	}
}

interface A{
	void run();
}

interface B {
	void run();
}

@FunctionalInterface
interface C extends A, B {
	//void display();
}

public class FunctionalInterfaceTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Mathematics maths = new MathsImpl();
		
		Mathematics maths = (a,b) -> a-b;
		Tester tester = (a, b) -> a + b;

		
		System.out.println("Addition: " + maths.substract(109, 210));
		
		System.out.println("Substraction: " + tester.test(100, 50));
		tester.display();
		Tester.show();
		

	}

}
