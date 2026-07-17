package property;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class propertyFile {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis=new FileInputStream("./newfolder/testData.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty("url");
		System.out.println(value);
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(prop.getProperty("url"));
		
		
		driver.findElement(By.id("Email")).sendKeys(prop.getProperty("un"));
		driver.findElement(By.id("Password")).sendKeys(prop.getProperty("pwd"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
	}

}
