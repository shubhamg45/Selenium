package Assignment1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Meesho {
	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.meesho.com/");
		driver.manage().window().fullscreen();
		Thread.sleep(10000); 
		driver.close();
		
	}
}
