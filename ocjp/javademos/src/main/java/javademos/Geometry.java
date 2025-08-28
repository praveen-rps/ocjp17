package javademos;

public sealed interface Geometry permits Square, Circle {
	
	double area(double value);

}
