package WebDriverMethod;

import java.awt.Dimension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
	/*	String title=driver.getTitle();
		System.out.println(title);
		
		Thread.sleep(5000);
		System.out.println(driver.getCurrentUrl());
		driver.close();*/
//		
         	Thread.sleep(3000);
//		driver.close();
	//	driver.manage().window().maximize();
	//	driver.manage().window().minimize();
         	org.openqa.selenium.Dimension oldSize=driver.manage().window().getSize();
         	System.out.println(oldSize);
         	Dimension newsize=new Dimension(500,500);
         	driver.manage().window().getSize();
         	
		Thread.sleep(3000);
		driver.quit();
		
	}

}
