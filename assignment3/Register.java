package assignment3;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector(".ico-register")).click();
		driver.findElement(By.cssSelector("#gender-male")).click();
		driver.findElement(By.cssSelector("input[name='FirstName']")).sendKeys("ganesh");
		driver.findElement(By.cssSelector("input[name='LastName']")).sendKeys("Kumar");
		driver.findElement(By.cssSelector("input[name='Email']")).sendKeys("gkumar"+System.currentTimeMillis()+"@gmail.com");
		driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("123456");
		driver.findElement(By.cssSelector("input[name='ConfirmPassword']")).sendKeys("123456");
		driver.findElement(By.cssSelector("input[name='register-button']")).click();
		driver.quit();
	}

}
