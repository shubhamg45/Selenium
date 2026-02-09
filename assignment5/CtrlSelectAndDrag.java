package assignment5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CtrlSelectAndDrag {
    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        Actions action = new Actions(driver);

        /* ================= MOBILE ACCESSORIES ================= */

        WebElement mobileCharger =
                driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
        WebElement mobileCover =
                driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
        WebElement mobileTarget =
                driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));

        // CTRL + select mobile items
        action.click(mobileCharger).clickAndHold(mobileCover).perform();
        action.dragAndDrop(mobileCharger,mobileTarget).release().perform();

        Thread.sleep(2000);

//        Laptop
        WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
        WebElement laptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
        WebElement laptopTarget = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));

        // CTRL + select laptop items
        action.click(laptopCharger).click(laptopCover).perform();
        action.clickAndHold(laptopCharger).moveToElement(laptopTarget).release().perform();

        Thread.sleep(2000);
        driver.quit();
    }

}
