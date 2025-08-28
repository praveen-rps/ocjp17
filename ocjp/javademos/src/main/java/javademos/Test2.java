package javademos;

class Test2 extends Test1{
	
	public void display2() {
		System.out.println("Value of x: " + x++); // This will cause a compilation error because x is final in Test1
		System.out.println("Inside the display method of Test2 class");
	}
	
}
