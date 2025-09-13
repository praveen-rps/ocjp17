package ocjp;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonedTimeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("ZonedTimeExample");
		
		ZonedDateTime zone1 = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		ZonedDateTime zone2 = ZonedDateTime.now(ZoneId.of("America/New_York"));
		ZonedDateTime zone3 = ZonedDateTime.now(ZoneId.of("Australia/Sydney"));
		
		System.out.println("Current time in Asia/Kolkata: " + zone1);
		System.out.println("Current time in America/New_York: " + zone2);
		System.out.println("Current time in Australia/Sydney: " + zone3);
			
		LocalDateTime ldt = LocalDateTime.now();
		ZonedDateTime convertedLdt = ldt.atZone(ZoneId.of("Australia/Sydney"));
		System.out.println("Converted LocalDateTime to ZonedDateTime: " + convertedLdt);
		
		ZoneId newYork = ZoneId.of("America/New_York");
		ZonedDateTime nyTime = ZonedDateTime.of(2025,3,9,1,30,0,0,newYork);	
		System.out.println("New York time before DST change: " + nyTime);
		ZonedDateTime nyTimeAfterDST = nyTime.plusHours(2);
		System.out.println("New York time after adding 2 hours (DST change): " + nyTimeAfterDST);
	}

}
