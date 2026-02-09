
package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

// Handling the Authentication Pop_Up

public class AuthenticationPopUp {
	public static void main(String[] args)throws AWTException, InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/ ");
		Robot bot = new Robot();
		
		for(int i=1;i<=2;i++) {
			bot.keyPress(KeyEvent.VK_A);
			bot.keyPress(KeyEvent.VK_D);
			bot.keyPress(KeyEvent.VK_M);
			bot.keyPress(KeyEvent.VK_I);
			bot.keyPress(KeyEvent.VK_N);
			Thread.sleep(2000);
			bot.keyPress(KeyEvent.VK_TAB);
		}
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_D);
		bot.keyRelease(KeyEvent.VK_M);
		bot.keyRelease(KeyEvent.VK_I);
		bot.keyRelease(KeyEvent.VK_N);
		bot.keyPress(KeyEvent.VK_ENTER);
		bot.keyRelease(KeyEvent.VK_ENTER);
		
		
	}

}
