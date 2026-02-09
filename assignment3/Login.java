package assignment3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector(".ico-login")).click();
		driver.findElement(By.cssSelector("input[autofocus='autofocus']")).sendKeys("rkumar@12gmail.com");
		driver.findElement(By.cssSelector(".password")).sendKeys("123456");
		driver.findElement(By.cssSelector("#RememberMe")).click();
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		WebElement fet=driver.findElement(By.cssSelector(".account"));
		System.out.println(fet.getText());
		driver.quit();
		
	}

}
