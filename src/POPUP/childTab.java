package POPUP;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class childTab {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/search?q=iphone+17&sid=tyy%2C4io&as=on&as-show=on&otracker=AS_QueryStore_OrganicAutoSuggest_1_7_na_na_na&otracker1=AS_QueryStore_OrganicAutoSuggest_1_7_na_na_na&as-pos=1&as-type=RECENT&suggestionId=iphone+17%7CMobiles&requestId=87a79f10-db5c-427e-8f17-cfbb214d1953&as-searchtext=iphone%2017");
		
		String id=driver.getWindowHandle();
		System.out.println(id);
		System.out.println("------------------------");
		
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]")).click();
		
		Set<String> allIds=driver.getWindowHandles();
		allIds.remove(id);
		
		for(String id1:allIds) {
		driver.switchTo().window(id1);
}

		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Buy now']")).click();
		
		Thread.sleep(3000);
		driver.quit();











}


}


