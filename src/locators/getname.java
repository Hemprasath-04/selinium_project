package locators;

import java.awt.Point;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class getname {

	  public static void main(String[] args) throws InterruptedException {
		  
		  WebDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://demowebshop.tricentis.com/");
		  
		  Thread.sleep(2000);
		  String tag=driver.findElement(By.id("small-searchterms")).getTagName();
		  System.out.println(tag);
		  
		  String css=driver.findElement(By.xpath("(//div[@class='listbox'])[2]")).getCssValue("font");
		  System.out.println(css);
		  
		org.openqa.selenium.Point loc=driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).getLocation();
		  System.out.println(loc);
		  System.out.println(loc.getX());
		  System.out.println(loc.getY());
		  
		  
		  Thread.sleep(2000);
	  }
}
