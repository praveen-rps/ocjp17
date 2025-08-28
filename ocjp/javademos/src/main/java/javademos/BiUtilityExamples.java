package javademos;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

public class BiUtilityExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BiPredicate<Integer,Integer> p1 = (a,b) -> a > b;
		
		BiFunction<Integer,Integer,Integer> f1 = (a,b) -> a + b;
		
		BiConsumer<Integer,Integer> c = (a,b) -> System.out.println("Sum of " + a + " and " + b + " is: " + (a+b));
		
		
		System.out.println("Is 10 greater than 5? " + p1.test(10, 5));
		System.out.println("Sum of 10 and 5 is: " + f1.apply(10, 5));
		c.accept(10, 5);
		
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		Consumer<Integer> c1 = x -> {
			int f = 1;
			for(int i=1;i<=x;i++) {
                f= f*i;
            }
			System.out.println("Factorial of " + x + " is: " + f);
		};
		
		nums.forEach(c1);

	}

}
