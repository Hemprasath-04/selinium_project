package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount {
	
	@Test(invocationCount=5, threadPoolSize=5)
	public void register() throws 2 
	{
		System.out.println("Register Test");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com");
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		driver.quit();
	}

}
