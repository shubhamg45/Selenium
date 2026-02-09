package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptPopUp {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.linkText("Alert with Textbox")).click();
		driver.findElement(By.cssSelector(".btn.btn-info")).click();
		Alert alt=driver.switchTo().alert();
		alt.sendKeys("Shubham");
		alt.accept();
		System.out.println(driver.findElement(By.id("demo1")).getText());
		
		driver.quit();
		
		
	}

}
