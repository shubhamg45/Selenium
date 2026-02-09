package Assignment1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Practo {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.practo.com/");
		driver.manage().window().fullscreen();
		Thread.sleep(2000);
		driver.close();
	}

}
