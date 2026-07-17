package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Find_element {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.name("email")).sendKeys("hemprasathk@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.name("pass")).sendKeys("Prasath@451");
		
	Thread.sleep(2000);
	
	driver.navigate().refresh();
	
	Thread.sleep(1000);
	
	driver.quit();

}
}