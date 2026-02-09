package utilityClass;

import org.openqa.selenium.By;

public class SearchField extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		login();
		driver.findElement(By.id("small-searchterms")).sendKeys("SDET");
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		Thread.sleep(2000);
		logout();
		Thread.sleep(2000);
		postCondition();
	}

}
