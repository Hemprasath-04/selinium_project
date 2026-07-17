package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class myvi {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://www.myvi.in/");
	    
	    Actions action=new Actions(driver);
	    
	    WebElement ele=driver.findElement(By.xpath("//div[contains(text(),'New Connection')]"));
	    
	    driver.findElement(By.xpath("//span[contains(text(),'Buy Prepaid SIM')]")).click();

        driver.findElement(By.xpath("//input[@placeholder='Enter PIN Code']")).sendKeys("600042");

        driver.findElement(By.xpath("//button[contains(text(),'>')]")).click();

        driver.findElement(By.xpath("//*[contains(text(),'365 days plan')]")).click();

        driver.findElement(By.xpath("//*[contains(text(),'Details')]")).click();


	    
	    Thread.sleep(15000);
	    
	    driver.quit();
	    

}
}