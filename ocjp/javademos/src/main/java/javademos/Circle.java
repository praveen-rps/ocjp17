package javademos;


/*
public final class Circle extends Shape{
	@Override
	public double area(double radius) {
		return Math.PI * radius * radius;
	}

	

}
*/

public final class Circle implements Geometry {
	@Override
	public double area(double radius) {
		return Math.PI * radius * radius;
	}
}