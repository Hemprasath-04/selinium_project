package Mouseover;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeys {
	
public static void main(String[] args) throws InterruptedException {
		 
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions action= new Actions(driver);
		WebElement ele=driver.findElement(By.id("small-searchterms"));
		
		action.click(ele).sendKeys("Book"+Keys.ENTER).perform();
//		action.sendKeys(ele,"Book").keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
//		
//		action.sendKeys(ele,"Book"+Keys.ENTER).perform();
		Thread.sleep(2000);
		
		driver.quit();
		
		
		
}
}
