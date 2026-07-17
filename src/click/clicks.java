package click;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class clicks {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		WebElement ele=driver.findElement(By.id("small-searchterms"));
		
		WebElement ele1=driver.findElement(By.xpath("//input[@value='Search']"));
		js.executeScript("arguments[0].value='Book';",ele);
		js.executeScript("arguments[0].click();",ele1);
		
		
		Thread.sleep(2000);
		
		driver.quit();
		
		
		
	}

}
