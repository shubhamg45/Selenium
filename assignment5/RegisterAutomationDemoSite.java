package assignment5;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class RegisterAutomationDemoSite {
	public static void main(String[] args) throws InterruptedException {
		// Launch Chrome Browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open Automation Demo Site
        driver.get("https://demo.automationtesting.in/Register.html");

        // First Name
        driver.findElement(By.xpath("//input[@placeholder='First Name']"))
                .sendKeys("Shubham");

        // Last Name
        driver.findElement(By.xpath("//input[@placeholder='Last Name']"))
                .sendKeys("Gawali");

        // Address
        driver.findElement(By.xpath("//textarea[@ng-model='Adress']"))
                .sendKeys("Pune, Maharashtra, India");

        // Email
        driver.findElement(By.xpath("//input[@type='email']"))
                .sendKeys("shubham@example.com");

        // Phone
        driver.findElement(By.xpath("//input[@type='tel']"))
                .sendKeys("9876543210");
        
        Actions act = new Actions(driver);
        act.keyDown(Keys.PAGE_DOWN);

        // Gender (Male)
        driver.findElement(By.xpath("//label[normalize-space()='Male']")).click();
        act.keyDown(Keys.PAGE_DOWN).perform();

        // Hobbies (Cricket & Movies)
        driver.findElement(By.id("checkbox1")).click();
        driver.findElement(By.id("checkbox2")).click();
        
        driver.findElement(By.id("Skills")).sendKeys("Java");
        
        driver.findElement(By.id("countries")).sendKeys("India");
  
      
        driver.findElement(By.id("yearbox")).sendKeys("1999");
        driver.findElement(By.xpath("//select[@placeholder='Month']")).sendKeys("May");
        driver.findElement(By.id("daybox")).sendKeys("10");
        

        driver.findElement(By.id("firstpassword")).sendKeys("Test@123");
      
        driver.findElement(By.id("secondpassword")).sendKeys("Test@123");
       
        driver.findElement(By.id("submitbtn")).click();

        Thread.sleep(3000);
        driver.quit();
	
		
	}

}
