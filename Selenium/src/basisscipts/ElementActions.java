package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementActions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement ustf=driver.findElement(By.id("name"));
		Thread.sleep(2000);
		
		ustf.sendKeys("Hemanth");
		Thread.sleep(2000);
		ustf.clear();
		Thread.sleep(2000);
		//driver.quit();
		

	}

}
