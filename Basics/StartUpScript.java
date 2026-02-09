package Basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	public static void main(String[] args) {
		// open the browser
		ChromeDriver driver= new ChromeDriver();
		
		// maximize the window
		driver.manage().window().maximize();
		
		//Enter into dws
		driver.get("https://demowebshop.tricentis.com/");
		
		//close browser
		driver.close();
	}

}
