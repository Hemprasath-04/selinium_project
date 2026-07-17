package SingleSelect;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		WebElement countryDD=driver.findElement(By.id("select3"));
		
		Select sel= new Select(countryDD);
		sel.selectByIndex(7);
		Thread.sleep(2000);
		sel.selectByValue("United Kingdom");
		Thread.sleep(2000);
		sel.selectByVisibleText("Poland");
		Thread.sleep(2000);
		sel.selectByContainsVisibleText("America");
		
		//sel.deselectAll();
		
		Thread.sleep(2000);
		sel.getWrappedElement().click();
		sel.getWrappedElement().sendKeys("Canada");	
		System.out.println(sel.getWrappedElement().getText());
		
		System.out.println(sel.isMultiple());
		Thread.sleep(2000);
		driver.quit();
		
		
		//multiple dropdown select
		/*driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		WebElement dropdown=driver.findElement(By.id("select-multiple-native"));
		Select sel=new Select(dropdown);
		

		sel.selectByIndex(3);
		Thread.sleep(2000);
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		Thread.sleep(2000);
		sel.selectByContainsVisibleText("Opna Women's Short S...");
		Thread.sleep(2000);
		sel.deselectAll();
		
        Thread.sleep(2000);*/
		
		
		

}
}