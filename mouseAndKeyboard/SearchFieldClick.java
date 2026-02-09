package mouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SearchFieldClick {
	// by using only KeyBoard Actions 
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions act =new Actions(driver);
		
		// loop for go to search field 
	  for(int i=1;i<7;i++) {
			act.keyDown(Keys.TAB).perform();
			Thread.sleep(1000);
	   }
	  
	  act.sendKeys("chocolate").keyDown(Keys.ENTER).perform();
	  Thread.sleep(2000);
	  
	  act.keyDown(Keys.TAB).click().perform();
	  Thread.sleep(2000);
	  driver.quit();
	  
	  
	}

}
