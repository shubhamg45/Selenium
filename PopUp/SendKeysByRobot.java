package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

// Learning Robot class 

public class SendKeysByRobot {
	public static void main(String[] args) throws AWTException, InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Robot bot = new Robot();
		for(int i=1;i<=6;i++) {
			bot.keyPress(KeyEvent.VK_TAB);
			Thread.sleep(1000);
		}
		bot.keyPress(KeyEvent.VK_S);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_H);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_U);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_B);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_S);
		bot.keyRelease(KeyEvent.VK_H);
		bot.keyRelease(KeyEvent.VK_U);
		bot.keyRelease(KeyEvent.VK_B);
		bot.keyRelease(KeyEvent.VK_TAB);
		
		
		bot.keyPress(KeyEvent.VK_ENTER);
		bot.keyRelease(KeyEvent.VK_ENTER);
		
		driver.quit();
		
		
	}

}
