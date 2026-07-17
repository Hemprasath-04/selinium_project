package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	    public static void main(String[] args) throws InterruptedException {
	    	          
	    	WebDriver driver= new ChromeDriver();
	    	
	    	driver.manage().window().maximize();
	    	driver.get("https://www.instagram.com/");
	    	
	    	Thread.sleep(3000);
	    	
	    	String value = driver.findElement(By.xpath("//span[text()='Log in]")).getAttribute("class");
	    	System.out.println(value);
	    	
	    	Thread.sleep(3000);
	    	driver.quit();
	    }
}
