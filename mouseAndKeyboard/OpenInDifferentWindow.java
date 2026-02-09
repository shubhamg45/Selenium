package mouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenInDifferentWindow {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
		WebElement book = driver.findElement(By.xpath("//a[contains(text(),'Books')]"));
		act.keyDown(Keys.SHIFT).click(book).perform();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
