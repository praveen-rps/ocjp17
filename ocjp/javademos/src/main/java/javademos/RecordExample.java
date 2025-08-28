package javademos;

record Person(String name, int age) {
	// Record automatically generates the constructor, getters, equals, hashCode,
	// and toString methods.
	
	public Person(String name) {
		this(name, 0); // Default age is set to 0 if not provided
    }
	

	public Person {
		if (age <= 0 || age >= 100) {
			throw new IllegalArgumentException("Age cannot be negative or More than 100 years");
		}
		// Additional validation can be added here if needed
	}
}

public class RecordExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Person p1 = new Person("Alice", 30);
			Person p2 = new Person("Bob", 25);
			Person p3 = new Person("Charlie");

			System.out.println(p1);
			System.out.println(p2);
			System.out.println(p3);
		} catch (IllegalArgumentException e) {
			System.out.println("Exception: " + e.getMessage());
		}

		// p1.name = "Charlie"; // This line will cause a compilation error because
		// records are immutable."

	}

}
