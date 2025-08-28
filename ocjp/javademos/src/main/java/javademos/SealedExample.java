package javademos;

public class SealedExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Geometry circle = new Circle();
		
		double result = switch(circle) {
		    case Circle c -> c.area(5);
            case Square s -> s.area(4);
            default -> throw new IllegalArgumentException("Unknown shape");
        };
		
		
		
	}

}
