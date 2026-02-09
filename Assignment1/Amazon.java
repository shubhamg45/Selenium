package Assignment1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/s?i=lawngarden&srs=210714140031&rh=n%3A210714140031&s=popularity-rank&_encoding=UTF8&content-id=amzn1.sym.3a7fc8e8-7378-4cda-b8f4-595b974a7b47&pd_rd_r=a700d9fd-97f1-4271-bd39-c88a3c381bb1&pd_rd_w=nj4r4&pd_rd_wg=9GuPg&pf_rd_p=3a7fc8e8-7378-4cda-b8f4-595b974a7b47&pf_rd_r=61GGBJXSFBNSHS4TSHQD&ref=pd_hp_d_hero_unk");
		driver.close();
		
	}

}
