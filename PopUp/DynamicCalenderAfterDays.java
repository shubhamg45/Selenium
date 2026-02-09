package PopUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DynamicCalenderAfterDays {
	public static void main(String[] args) throws InterruptedException {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate plusDate = date.plusDays(120);
		System.out.println(plusDate);
		
		System.out.println("______________________");
		DateTimeFormatter format =DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String today=format.format(date);
		String afterDate=format.format(plusDate);
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://easemytrip.com/");
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[contains(@id,'"+today+"')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click();
		for(;;) {
			try {
				driver.findElement(By.xpath("//li[contains(@id,'"+afterDate+"')]")).click();
				break;
			}
			catch (Exception e) {
				driver.findElement(By.id("img2Nex")).click();
			}
			Thread.sleep(2000);
		}
		driver.quit();
	}

}
