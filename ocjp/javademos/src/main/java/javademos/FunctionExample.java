package javademos;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

@FunctionalInterface
interface Interface1 {
   void print();
   int hashCode();
}


class Employee {
	String name;
	double basic;
	double salary;
	Employee(){
		
	}

	Employee(String name, double basic) {
		this.name = name;
		this.basic = basic;
	}

	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBasic() {
		return basic;
	}

	public void setBasic(double basic) {
		this.basic = basic;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", basic=" + basic + ", salary=" + salary + "]";
	}
	
	
	
}

public class FunctionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Supplier<Integer> s = () -> (int) (Math.random()*100000);
		
		
		Consumer<Employee> c = emp -> {
			System.out.println("Name of the Employee"+ emp.getName());
			System.out.println("Basic Salary of the Employee"+ emp.getBasic());
			System.out.println("Salary of the Employee"+ emp.getSalary());
		};
		
		Function<Integer,Integer> f1 = x -> x * x;
		Function<Integer,Integer> f2 = x -> x/2;
		Function<String,String> f3 = str -> str.toUpperCase();
		Function<Employee, Employee> f6 = emp -> {
			double da = emp.basic * 0.55;
			double hra = emp.basic * 0.15;
			emp.setSalary(emp.basic + da + hra);
			return emp;
		};
		
		System.out.println("Square of 5: " + f1.apply(5)); // 25
		System.out.println("Half of 10: " + f2.apply(10)); // 5
		System.out.println("Uppercase of 'hello': " + f3.apply("hello")); // HELLO
		
		// Chaining functions
		Function<Integer,Integer> f4 = f1.andThen(f2);
		System.out.println("Square of 6 then half: " + f4.apply(5)); // 18
		
		Function<Integer,Integer> f5 = f1.compose(f2);
		System.out.println("Half of square of 6: " + f5.apply(5)); // 18
		
		Employee emp1 = new Employee("Praveen",2000);
		Employee emp3 = new Employee("Kumar",4000);
		System.out.println("Before applying function: " );
		System.out.println(emp1);
		System.out.println("After Applying the funciton");
		
		Employee emp2 = f6.apply(emp1);
		c.accept(emp2);
		Employee emp4 = f6.apply(emp2);
		c.accept(emp4);
		
		System.out.println("Generated random number: " + s.get());
		System.out.println("Generated random number: " + s.get());
		System.out.println("Generated random number: " + s.get());

	}

}
