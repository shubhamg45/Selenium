package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderPopUp3 {
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		ChromeDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Robot robot = new Robot();
		//KeyEvent is the class from AWT.event package
		robot.keyPress(KeyEvent.VK_TAB);  // virtual key(VK).
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		
		driver.findElement(By.id("#ddate")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("#snd_6_14/02/2026")).click();
	}

}
