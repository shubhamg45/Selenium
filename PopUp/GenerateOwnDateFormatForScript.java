package PopUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GenerateOwnDateFormatForScript {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate plusDate = date.plusDays(120);
		System.out.println(plusDate);
		
		System.out.println("______________________");
		DateTimeFormatter format =DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println(format.format(plusDate));
		System.out.println(format.format(date));
	}

}
