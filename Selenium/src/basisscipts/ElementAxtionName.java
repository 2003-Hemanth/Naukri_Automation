package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementAxtionName {

	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver= new ChromeDriver();
		  Thread.sleep(3000);
		  driver.get("https://www.facebook.com/");
		  Thread.sleep(3000);
		  WebElement a=driver.findElement(By.name("email"));
		  Thread.sleep(3000);
		  a.sendKeys("Hemanth@gmail.com");
		  Thread.sleep(3000);
		  a.clear();
		  Thread.sleep(5000);
		  //driver.quit();
		  

	}

}
