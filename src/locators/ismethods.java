package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ismethods {

	  public static void main(String[] args) throws InterruptedException {
		  
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		  
		Thread.sleep(2000);
		  
		System.out.println(driver.findElement(By.xpath("(//img[@alt='Tricentis Demo Web Shop'])")).isDisplayed());
		
		System.out.println(driver.findElement(By.id("pollanswers-1")).isSelected());
		
		System.out.println(driver.findElement(By.name("NewsletterEmail")).getAriaRole());
		
		System.out.println(driver.findElement(By.id("newsletter-subscribe-button")).getAccessibleName());
		
		
		driver.quit();
		
		
		  
	  }
}