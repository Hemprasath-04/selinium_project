package Mouseover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Scroll {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions action= new Actions(driver);
		
		action.scrollByAmount(0,500).perform();
		
		WebElement ele=driver.findElement(By.xpath("//h3[text()='Customer service']"));
		
		//action.scrollToElement(ele).perform();
		
		//action.scrollFromOrigin(ScrollOrigin.fromElement(ele), 0,100 ).perform();
		
		Thread.sleep(1000);
		driver.quit();
}}