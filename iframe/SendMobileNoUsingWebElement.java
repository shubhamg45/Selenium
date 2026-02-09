package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendMobileNoUsingWebElement {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dream11.com/fantasy-football/");
		
		WebElement iframe = driver.findElement(By.className("send-sms-iframe"));
		driver.switchTo().frame(iframe);
		driver.findElement(By.id("regEmail")).sendKeys("9876543210");
		driver.quit();
	}

}
