package assignment6;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AgodaApplicationCalaender {
	public static void main(String[] args) throws InterruptedException {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate plusDate = date.plusDays(120);
		System.out.println(plusDate);
		System.out.println("______________________");
		DateTimeFormatter format =DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String today=format.format(date);
		String afterDate=format.format(plusDate);
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.agoda.com/");
		driver.findElement(By.id("check-in-box")).click();
		Thread.sleep(2000);
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[contains(@aria-label,'Sat Jan 31 2026 ')]")).click();
				break;
			}
			catch (Exception e) {
				driver.findElement(By.xpath("//button[@leadingicon='fill.arrow.thin-back'])[2]")).click();
			}
		}
	}

}
