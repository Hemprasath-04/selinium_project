package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByInAndDep {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/realme-p4r-5g-silver-glare-128-gb/p/itmb42ae388c1ef6?pid=MOBHMYR3EJZ8J2ES&lid=LSTMOBHMYR3EJZ8J2ESJIJD96&marketplace=FLIPKART&q=mobiles&store=tyy%2F4io&srno=s_1_1&otracker=search&otracker1=search&fm=organic&iid=en_P9j7cDIPPRfeCxYK2dSLe6bF14X6mqgFhsre9Z8BhL05298K3qDTUKwC1-gxH_RNhVL1j8XVvrGUb5LX6HsCMf2qxfR-OhDCLQjSXrhuAYFesV0LjCTCcRN6XJlKhKnQ&ppt=hp&ppn=homepage&ssid=r9eq0pdca80000001782192392528&qH=eb4af0bf07c16429&ov_redirect=true");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]/../../div[2]/div[1]/div/div[1]/₹18,999)")).click();
	
		Thread.sleep(2000);	
	}

}
