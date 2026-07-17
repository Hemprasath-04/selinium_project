package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.get("https://www.amazon.in/");
		
	//	WebElement ie=driver.findElement(By.id("FirstName"));
		WebElement he=driver.findElement(By.id("twotabsearchtextbox"));
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Books"+Keys.ENTER);
		
		//ie.sendKeys("hem"+Keys.ENTER);
		Thread.sleep(2000);
		//ie.clear();
		//ie.sendKeys("prasath");
		Thread.sleep(2000);
		he.clear();
		
		
		//driver.findElement(By.id("FirstName")).sendKeys("hem");
		
		Thread.sleep(2000);
		driver.quit();
	}

}
