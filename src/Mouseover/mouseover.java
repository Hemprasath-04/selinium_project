package Mouseover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseover {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions action= new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Register"));
		//action.moveToElement(ele).perform();
		action.moveByOffset(ele.getLocation().getX(),ele.getLocation().getY()).perform();
		
		//action.moveToLocation(ele.getLocation().getX(), ele.getLocation().getY()).perform();
		
		//action.moveToElement(ele).pause(2000).click().perform();
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
