package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absolute_Xpath {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	//("https://student.qspiders.com/login");
		
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(2000);
		//driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/div[1]/div/div/div/div/div/div[1]/div/input")).sendKeys("hemprasathk@gmail.com");
		//driver.findElement(By.xpath("//input[@name='email']")).sendKeys("hemprasathk@gmail.com");
		//driver.findElement(By.xpath("//span[text()='Login']")).click();
		
		driver.findElement(By.xpath("(//div[contains(@class,'1xila8y')])[1]")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}
