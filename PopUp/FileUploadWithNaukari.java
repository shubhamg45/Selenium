package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadWithNaukari {
	public static void main(String[] args) throws AWTException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount/");
		driver.findElement(By.id("#name")).sendKeys("Shubham");
		Robot bot= new Robot();
		bot.keyPress(KeyEvent.VK_TAB);
		driver.findElement(By.id("#email")).sendKeys("Sg12@gmail.com");
		bot.keyPress(KeyEvent.VK_TAB);
		driver.findElement(By.id("#password")).sendKeys("123456");
		bot.keyPress(KeyEvent.VK_TAB);
		driver.findElement(By.id("#mobile")).sendKeys("9988776655");
		bot.keyPress(KeyEvent.VK_TAB);
		
		
		WebElement sendWordFile= driver.findElement(By.xpath("//h2[@class='main-3'][1]"));
		sendWordFile.click();
		WebElement sendWordFile1= driver.findElement(By.id("resumeUpload"));
		sendWordFile1.sendKeys("D:\\Penguin.docx");
	}

}
