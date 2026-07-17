package Timeouts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicit {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12000));
		Thread.sleep(4000);
		driver.findElement(By.name("name")).sendKeys("Hem");
		
		Thread.sleep(3000);
		driver.quit();
	}

}
              