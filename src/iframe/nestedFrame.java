package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestedFrame {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		
		Thread.sleep(2000);
		
	/*	driver.switchTo().frame(0).switchTo().frame(0);
		
		driver.findElement(By.id("email")).sendKeys("hem@gmail.com");
		
		driver.switchTo().parentFrame().switchTo().parentFrame();
		
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();*/
		
        // NESTED MULTIPLE FRAME	// NESTED MULTIPLE FRAME	
		// NESTED MULTIPLE FRAME	// NESTED MULTIPLE FRAME	
		// NESTED MULTIPLE FRAME	// NESTED MULTIPLE FRAME	
		// NESTED MULTIPLE FRAME	// NESTED MULTIPLE FRAME	
		// NESTED MULTIPLE FRAME	// NESTED MULTIPLE FRAME	
	
		
		
		driver.switchTo().frame(0).switchTo().frame(0).switchTo().frame(0);
		
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		
		driver.switchTo().parentFrame().switchTo().parentFrame().switchTo().parentFrame();
		driver.switchTo().frame(0).switchTo().frame(0).switchTo().frame(1);
		//driver.switchTo().parentFrame().switchTo().parentFrame().switchTo().parentFrame();
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		
		driver.switchTo().parentFrame().switchTo().parentFrame().switchTo().parentFrame();
		driver.switchTo().frame(0).switchTo().frame(0).switchTo().frame(2);
		
		driver.findElement(By.id("confirm")).sendKeys("Admin@1234");
		driver.switchTo().parentFrame().switchTo().parentFrame().switchTo().parentFrame();
		driver.switchTo().frame(0).switchTo().frame(0).switchTo().frame(3);
		driver.findElement(By.id("submitButton")).click();
		
		
		
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//section[text()='Captcha']")).click();
		

		Thread.sleep(2000);
		
		driver.quit();
		
		
	}
}
