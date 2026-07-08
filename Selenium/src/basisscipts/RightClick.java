package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions a=new Actions(driver);
		a.contextClick().perform();
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.xpath("//span[.='right click me']"));
		a.contextClick(ele).perform();
		driver.quit();
		

	}

}
