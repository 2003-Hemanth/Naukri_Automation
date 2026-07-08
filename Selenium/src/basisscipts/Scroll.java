package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
		Actions a=new Actions(driver);
		Thread.sleep(2500);
		a.scrollByAmount(0,800).perform();
		Thread.sleep(2000);
		a.scrollByAmount(0,-500).perform();
		Thread.sleep(3000);
		WebElement ele=driver.findElement(By.xpath("//h3[.='Free Materials']"));
		a.scrollToElement(ele).perform();

	}

}
