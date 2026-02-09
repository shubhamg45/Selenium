package Basics;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {
	public static void main(String[]args) {
		ChromeDriver driver = new ChromeDriver();
		for(int i=0;i<=10;i++) {
		driver.get("https://www.instagram.com"); 
        driver.manage().window().maximize();
		}
	}
}

