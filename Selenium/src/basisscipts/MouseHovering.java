package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHovering {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		Actions a= new Actions(driver);
		WebElement ele=driver.findElement(By.xpath("//p[.='API Testing Concepts']"));
		//a.moveToElement(ele).perform();
		a.moveToElement(ele, 50, 20).perform();
		

	}

}
