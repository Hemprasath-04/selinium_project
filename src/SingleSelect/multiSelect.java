package SingleSelect;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class multiSelect {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
	WebElement dropdown= driver.findElement(By.id("select-multiple-native"));
	Select sel=new Select(dropdown);
	
	sel.selectByIndex(3);
	Thread.sleep(2000);
	sel.selectByVisibleText("Fjallraven - Foldsac...");
	Thread.sleep(2000);
	sel.selectByContainsVisibleText("Opna Women's Short S...");
	Thread.sleep(2000);
	
	System.out.println(sel.getFirstSelectedOption().getText());
	System.out.println();
	
	List<WebElement> selected = sel.getAllSelectedOptions();
	
	for(WebElement webElement:selected) {
		System.out.println(webElement.getText());
		
	}
	
	System.out.println();
	
	List<WebElement> all=sel.getOptions();
	for(WebElement webElement:all) {
		System.out.println(webElement.getText());
	}
	
	
	sel.deselectAll();
	System.out.println(sel.isMultiple());
	Thread.sleep(2000);
}
}