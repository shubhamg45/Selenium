package iframe;

import org.openqa.selenium.chrome.ChromeDriver;

public class Signup {
	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/index.html");
	}

}
