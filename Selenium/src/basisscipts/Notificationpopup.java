package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Notificationpopup {

	public static void main(String[] args) throws InterruptedException {
		 ChromeOptions co=new ChromeOptions();
				 co.addArguments("__disable-notifications");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.id("browNotButton"));
		ele.click();

	}

}
