
package click;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class jscript {

	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demo.automationtesting.in/Alerts.html#google_vignette");
	    
	    driver.findElement(By.xpath("//button[contains(text(),'alert')]")).click();
	    driver.switchTo().alert().accept();
	    
	    driver.findElement(By.partialLinkText("Alert with OK & Cancel")).click();
	    
	    Alert ele= driver.switchTo().alert();
	    System.out.println(ele.getText());
	    ele.accept();
	    
	    driver.findElement(By.partialLinkText("Alert with Textbox")).click();
	    driver.findElement(By.xpath("//button[contains(Text()='prompt')]")).click();
	    
	    Alert ele1= driver.switchTo().alert();
	    ele1.sendKeys("Selenium");
	    
	    Thread.sleep(2000);
	    ele1.accept();
	    
	    Thread.sleep(2000);
	    
	    driver.quit();
}
}
