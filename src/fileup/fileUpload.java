package fileup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v146.filesystem.model.File;

public class fileUpload {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.id("resume")).sendKeys("C:\\Users\\Thamizh_Hem\\Downloads\\accenture.pdf");
		Thread.sleep(2000);
		
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		
		File file=new File("C:\\Users\\Thamizh_Hem\\Downloads\\accenture.pdf");
		
		String path=file.getAbsolutePath();
		
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(path);
		
		Thread.sleep(2000);
		
		driver.quit();
	  
		
	}
}
