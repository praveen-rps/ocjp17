package javademos;


@FunctionalInterface
interface Maths{
	int add(int a, int b);
	int subtract(int a, int b);
}

public class TestFinal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test1 t1 = new Test1();
		t1.display();
		
		Test2 t2 = new Test2();
		t2.display();

	}

}
