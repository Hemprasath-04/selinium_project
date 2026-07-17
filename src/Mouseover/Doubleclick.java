package Mouseover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Actions action=new Actions(driver);
		WebElement ele=driver.findElement(By.xpath("//button"));
		action.moveToElement(ele).doubleClick().perform();
		action.doubleClick(ele).perform();
		
		WebElement ele1=driver.findElement(By.xpath("//span[text()='right click me]"));
		action.contextClick(ele1).perform();
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}}