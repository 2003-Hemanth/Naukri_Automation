package basisscipts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickandHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);
		Actions a=new Actions(driver);
		WebElement circle=driver.findElement(By.id("circle"));
		a.clickAndHold().perform();
		a.release().perform();
		//a.clickAndHold(circle).perform();
		//a.pause(Duration.ofSeconds(3));
		//a.release(circle).perform();

	}

}
