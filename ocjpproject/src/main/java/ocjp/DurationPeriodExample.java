package ocjp;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;

public class DurationPeriodExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalDateTime ldt = LocalDateTime.now();
		System.out.println("Current LocalDateTime: " + ldt);
		
		System.out.println("DurationPeriodExample");
		LocalTime start = LocalTime.of(10, 30, 0);
		LocalTime end = LocalTime.of(12, 45, 30);
		Duration duration = Duration.between(start, end);
		System.out.println("Duration between " + start + " and " + end + " is: " + duration);
		duration.getUnits().forEach(unit -> {
			System.out.println(unit + ": " + duration.get(unit));
		});

		
		LocalDate dob = LocalDate.of(1979, 1, 19);
		LocalDate currentDate = LocalDate.now();
		
		Period age = Period.between(dob, currentDate);
		System.out.println("Age is: " + age.getYears() + " years, " + age.getMonths() + " months, and " + age.getDays() + " days.");
		
		LocalDate ltd1 = LocalDate.now().plusDays(1);
		LocalDate nextSaturday = ltd1.with(TemporalAdjusters.nextOrSame(java.time.DayOfWeek.SATURDAY));
		System.out.println("Next or same Saturday from " + ltd1 + " is: " + nextSaturday);
		
		LocalDate previousSaturday = ltd1.with(TemporalAdjusters.previousOrSame(java.time.DayOfWeek.SATURDAY));
		System.out.println("Previous or same Saturday from " + ltd1 + " is: " + previousSaturday);
		
		
		LocalDate firstDayOfMonth = ltd1.with(TemporalAdjusters.firstDayOfMonth());
		System.out.println("First day of month from " + ltd1 + " is: " + firstDayOfMonth);
		LocalDate lastDayOfMonth = ltd1.with(TemporalAdjusters.lastDayOfMonth());
		System.out.println("Last day of month from " + ltd1 + " is: " + lastDayOfMonth);
		
		LocalDate firstDayOfNextMonth = ltd1.with(TemporalAdjusters.firstDayOfNextMonth());
		System.out.println("First day of next month from " + ltd1 + " is: " + firstDayOfNextMonth);
		LocalDate firstDayOfYear = ltd1.with(TemporalAdjusters.firstDayOfYear());
		System.out.println("First day of year from " + ltd1 + " is: " + firstDayOfYear);
		LocalDate lastDayOfYear = ltd1.with(TemporalAdjusters.lastDayOfYear());
		System.out.println("Last day of year from " + ltd1 + " is: " + lastDayOfYear);
		
		
		YearMonth ym = YearMonth.of(2023, 2);
		System.out.println(ym.isValidDay(29));
		
		LocalDate febDate = LocalDate.of(2025,6,9);
		int weekOfYear = febDate.get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR);
		int  quarter = febDate.get(java.time.temporal.IsoFields.QUARTER_OF_YEAR);
		
		System.out.println("Week of year: " + weekOfYear);
		System.out.println("Quarter of year: " + quarter);
	
	
	}

}
