package WebDriverMethod;


import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_cookies {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://www.facebook.com/");
	driver.manage().deleteAllCookies();
	Thread.sleep(3000);
    driver.manage().deleteCookieNamed("datr");
	System.out.println(driver.manage().getCookieNamed("datr"));
	System.out.println();
	
	Thread.sleep(3000);
//	driver.close();

	Set<Cookie> allCookies = driver.manage().getCookies();
	
	for(Cookie i:allCookies) {
		System.out.println(i);
		
}
	driver.close();
}

}