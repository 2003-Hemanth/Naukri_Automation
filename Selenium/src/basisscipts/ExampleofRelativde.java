package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ExampleofRelativde {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
		WebElement ref=driver.findElement(By.name("last_name"));
		WebElement fntf=driver.findElement(RelativeLocator.with(By.name("first_name")).above(ref));
		fntf.sendKeys("Hemanth");
		WebElement emailtf=driver.findElement(RelativeLocator.with(By.name("email")).below(ref));
		emailtf.sendKeys("Hemanth@gmail.com");
		Thread.sleep(2000);
		driver.quit();
		
		
		

	}

}
