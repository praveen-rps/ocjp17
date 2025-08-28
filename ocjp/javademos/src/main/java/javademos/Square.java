package javademos;

/*
public final class Square extends Shape {
	@Override
	   public double area(double radius) {
	      return Math.PI * radius * radius;
	   }

}
*/

public final class Square implements Geometry {
	@Override
	public double area(double side) {
		return side * side;
	}

	
}