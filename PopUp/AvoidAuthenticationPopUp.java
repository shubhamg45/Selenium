package PopUp;


import org.openqa.selenium.chrome.ChromeDriver;

public class AvoidAuthenticationPopUp {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Syntax : https://username:password@remainingUrl
		
		driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/ ");
		
	}

}
