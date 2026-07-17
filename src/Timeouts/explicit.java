package Timeouts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicit {
	
	
		
		public static void main(String[] args) throws InterruptedException {
			
			
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			
			WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name"))).sendKeys("JSp");
			
			driver.get("https://www.selenium.dev/downloads/");
			wait.until(ExpectedConditions.titleContains("Downloads"));
			
			driver.findElement(By.xpath("//span[text()='Project']")).click();
			wait.until(ExpectedConditions.urlContains("Projects"));
			driver.findElement(By.xpath("//span[text()='Support']")).click();
			
	
			Thread.sleep(4000);

}
}