package Assignment1;

import org.openqa.selenium.chrome.ChromeDriver;

public class AiPanthers {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://aipanthers.com/");
		driver.close();
	}

}
