package Assignment2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement register=driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(3000);
		WebElement login=driver.findElement(By.className("ico-login"));
		login.click();
		Thread.sleep(3000);
		WebElement cart=driver.findElement(By.className("cart-label"));
		cart.click();
		Thread.sleep(3000);
		WebElement wishList=driver.findElement(By.className("ico-wishlist"));
		wishList.click();
		Thread.sleep(3000);
		driver.close();
		
	}

}
