package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//using tagname() locator 
		WebElement searchField=driver.findElement(By.tagName("input"));
		searchField.sendKeys("iphone");
		Thread.sleep(3000);
		driver.close();		
	}
}
