package ocjp;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;


public class LocalTimeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalTime time 	 = LocalTime.now();
		System.out.println("Current Time: " + time);
		
		LocalTime specificTime = LocalTime.of(12, 30, 45);
		System.out.println("Specific Time: " + specificTime);
		
		LocalTime parsedTime = LocalTime.parse("10:15:30");
		System.out.println("Parsed Time: " + parsedTime);
		
		System.out.println("Time Methods");
		System.out.println("Hour: " + time.getHour());
		System.out.println("Minute: " + time.getMinute());
		System.out.println("Second: " + time.getSecond());
		System.out.println("Nano: " + time.getNano());
		
		
		System.out.println("Is Before: " + time.isBefore(specificTime));
		System.out.println("Is After: " + time.isAfter(specificTime));
		System.out.println("Is Equal: " + time.equals(specificTime));
		
		System.out.println("Time with added hours and minutes:");
		System.out.println("Original Time: " + time);
		System.out.println("After adding 2 hours and 15 minutes: " + time.plusHours(2).plusMinutes(15));
		LocalTime newTime = time.plusHours(2).plusMinutes(15);
		
		LocalTime nowTime = LocalTime.of(10,30);
		
		System.out.println("With changed minute:"+ nowTime.withMinute(40));
		
		
		System.out.println("Utitlity Methods");
		System.out.println(nowTime.toSecondOfDay());
		System.out.println(nowTime.toNanoOfDay());
		
		System.out.println(nowTime.truncatedTo(ChronoUnit.SECONDS));
		
        System.out.println(nowTime.truncatedTo(ChronoUnit.MINUTES));
        
        System.out.println(LocalTime.MIN);
        System.out.println(LocalTime.MAX);
        System.out.println(LocalTime.NOON);
        System.out.println(LocalTime.MIDNIGHT);
	}

}
