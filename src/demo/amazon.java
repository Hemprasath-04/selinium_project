package demo;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class amazon {

	
public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_7hz2t19t5c_e&adgrpid=155259815513&hvpone=&hvptwo=&hvadid=815461303151&hvpos=&hvnetw=g&hvrand=7418349144319177421&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9196749&hvtargid=kwd-10573980&hydadcr=14453_2462831&gad_source=1");
	    
	 
	    WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
	    search.sendKeys("mobiles");
	    driver.findElement(By.id("nav-search-submit-button")).click();
	    
	   
	    TakesScreenshot ts=(TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./screenshots/whatsapp.png");
		FileHandler.copy(temp, dest);
		
	    Thread.sleep(2000);
	    
	    
}}
