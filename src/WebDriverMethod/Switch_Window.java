package WebDriverMethod;

import java.net.http.WebSocket;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switch_Window {
     
	 public static void main(String[] args) {
		 
		 WebDriver driver=new ChromeDriver();
		 
		 driver.manage().window().maximize();
		 driver.get("https://flipkart.com/");
		 
		 driver.switchTo().newWindow(WindowType.TAB);
	 }
}
