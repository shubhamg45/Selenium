package PopUp;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AvoidNotifiacations {
	public static void main(String[] args) throws InterruptedException {
// this is ChromeOptions class used to avoid the Notifications from the browser.
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifiactions");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");		
	    Thread.sleep(10000);	    
	    driver.quit();		
	}
}
