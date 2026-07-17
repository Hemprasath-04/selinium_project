package demo;
import java.io.File;
import java.time.Duration;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class zepto {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.zepto.com/");

        WebElement search = driver.findElement(By.xpath("//input[@placeholder='Search for over 5000 products']"));

        // Apple
        search.sendKeys("Apple");

        driver.findElement(By.xpath("(//*[text()='Add'])[1]")).click();

        search.sendKeys(Keys.CONTROL + "a");
        search.sendKeys(Keys.DELETE);

        // Mango
        search.sendKeys("Mango");

        driver.findElement(By.xpath("(//*[text()='Add'])[1]")).click();

        search.sendKeys(Keys.CONTROL + "a");
        search.sendKeys(Keys.DELETE);

        // Orange
        search.sendKeys("Orange");

        driver.findElement(By.xpath("(//*[text()='Add'])[1]")).click();

        TakesScreenshot ts=(TakesScreenshot)driver;
        File src=ts.getScreenshotAs(OutputType.FILE);
        File des=new File("./Screenshots/Zepto.png");
        FileHandler.copy(src, des);
		

        driver.quit();
    }
}