package javademos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

class User{
	String username;
    String password;
    User(){
    	
    }
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}

public class PredicateExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
		List<Integer> result = new ArrayList<Integer>();
		
	
		Predicate<Integer> p1 = n -> n > 10;
		Predicate<Integer> p2 = n -> n%2==0;
		Predicate<String> p3 = str -> str.length() > 5;
		Predicate<String> p4 = str -> str.contains("Java");
		
		System.out.println("Is 15 greater than 10? " + p1.test(5)); // true
		System.out.println("Is 8 even? " + p2.test(11)); // true
		System.out.println("Is 'HelloWorld' length greater than 5? " + p3.test("HelloWorld")); // true
		System.out.println("Does 'Java Programming' contain 'Java'? " + p4.test("Java Programming")); // true
		
		System.out.println(p1.and(p2).test(12)); // true
		System.out.println(p1.or(p2).test(1)); // true
		System.out.println(p1.negate().test(1));
		
		User user1 = new User("admin","admin"); User user2 = new User("admin","1234");
		
		Predicate<User> p5 = user -> user.getUsername().equals("admin") && user.getPassword().equals("admin");
		
		if (p5.test(user1)) {
			System.out.println("User is authenticated successfully.");
		} else {
			System.out.println("User authentication failed.");
		}
		
		
		
		
		
	}

}
