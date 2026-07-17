package Mouseover;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragAndDrop {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selenium08.blogspot.com/2020/01/drag-drop.html");
		
		Actions action= new Actions(driver);
		
		WebElement drag=driver.findElement(By.id("draggable"));
		WebElement drop=driver.findElement(By.id("droppable"));
		
		//action.dragAndDrop(drag, drop).perform();
		
		action.clickAndHold(drag).pause(2000).release(drop).perform();
		
		Thread.sleep(3000);
		
		driver.get("https://www.flipkart.com/search?q=iphone&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
		
		WebElement ele=driver.findElement(By.xpath("(//div[@class='G12X4V'])[1]"));
		action.dragAndDropBy(ele,50,0).perform();
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
