package fileup;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileDownload {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.selenium.dev/downloads/");
		
		Actions act=new Actions(driver);
		act.scrollByAmount(0,400).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//p[contains(text(),'Stable')]/a)[3]")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
