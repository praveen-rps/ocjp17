package ocjp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocalDateExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalDate today = LocalDate.now();
		LocalDate birthday = LocalDate.of(1990, 1, 1);
		
		System.out.println(today);
		System.out.println(birthday);
		
		System.out.println(today.isAfter(birthday));
		System.out.println(today.isBefore(birthday));
		System.out.println(today.isEqual(birthday));
		
		System.out.println(today.getYear());
		System.out.println(today.getMonth());
		System.out.println(today.getMonthValue());
		System.out.println(today.getDayOfMonth());
		System.out.println(today.getDayOfWeek());
		System.out.println(today.getDayOfYear());
		System.out.println(today.lengthOfMonth());
		
		System.out.println(today.plusDays(10));
		System.out.println(today.minusDays(10));
		System.out.println(today.plusWeeks(2));
		System.out.println(today.minusWeeks(2));
		System.out.println(today.plusMonths(3));
		System.out.println(today.minusMonths(3));
		System.out.println(today.plusYears(5));
		System.out.println(today.minusYears(5));
		System.out.println(today.withDayOfMonth(15));
		
		System.out.println(today.format(DateTimeFormatter.BASIC_ISO_DATE));
		System.out.println(today.format(DateTimeFormatter.ISO_DATE));
		System.out.println(today.format(DateTimeFormatter.ISO_LOCAL_DATE));
		
		System.out.println("Different Date and Time Formatters ");
		System.out.println(today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		System.out.println(today.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		System.out.println(today.format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
		System.out.println(today.format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
		System.out.println(today.format(DateTimeFormatter.ofPattern("E, dd MMM yyyy")));
		System.out.println(today.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy")));
		
		
		System.out.println("Parsing Dates from String");
		
		DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter formatter2 = DateTimeFormatter.BASIC_ISO_DATE;
		
		String dateString1 = "25/12/2023";
		
		LocalDate parsedDate1 = LocalDate.parse(dateString1, formatter1);
		System.out.println(parsedDate1);
		
		LocalDate parsedDate2 = LocalDate.parse("20231225", formatter2);
		System.out.println(parsedDate1);
		
		System.out.println("Local Language Support");
		DateTimeFormatter frenchFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", java.util.Locale.FRENCH);
		System.out.println(today.format(frenchFormatter));
		DateTimeFormatter italianFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", java.util.Locale.ITALIAN);
		System.out.println(today.format(italianFormatter));
		DateTimeFormatter germanFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", java.util.Locale.GERMAN);
		System.out.println(today.format(germanFormatter));
		

	}

}
