package selenium_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class basics {
	
	public static void main(String[] args) throws InterruptedException {
		
		//ChromeDriver drive=new ChromeDriver();
		//EdgeDriver driver= new EdgeDriver();
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.close();
		driver=new EdgeDriver();
		
	}

}
