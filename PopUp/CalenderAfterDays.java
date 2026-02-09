package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderAfterDays {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://easemytrip.com/");
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("fiv_5_30/01/2026")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(2000);
		for(;;) {
			try {
			    driver.findElement(By.id("six_0_31/05/2026")).click();
			    break;
			}
			catch (Exception e) {
				driver.findElement(By.id("img2Nex")).click();
			}
			Thread.sleep(2000);
		}
		Thread.sleep(2000);
		driver.quit();
	}
}
