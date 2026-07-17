import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class example {
public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.id("_GWA7aoilOuCUseMPs7bf4A4_61")).click();
		driver.findElement(By.name("q")).sendKeys("Laptop"+Keys.ENTER);
		
		Thread.sleep(3000);
		driver.quit();
	}
}
