package basisscipts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Task1 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/progress/element?sublist=2");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		WebElement et=driver.findElement(By.xpath("//input[@class='bg-gray-50 border border-gray-300 text-gray-900 sm:text-sm rounded-lg focus:ring-primary-600 focus:border-primary-600 block w-1/3 p-2.5 dark:placeholder-gray-400 focus:bg-[rgb(240,240,240)]']"));
		 et.sendKeys("5");
		 WebElement btn=driver.findElement(By.xpath("//button[.='Start']"));
		 btn.click();
		 
		 WebDriverWait ww = new WebDriverWait(driver, Duration.ofSeconds(5));
		  WebElement ele1 = driver.findElement(By.xpath("//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-[33%] ease-linear transition-all duration-150']"));
		ww.until(ExpectedConditions.visibilityOf(ele1));
		Select s=new Select(ele1);
		s.selectByVisibleText("Yes");
		
		//driver.findElement(By.xpath("//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-[33%] ease-linear transition-all duration-150']"));
		
	

	}

}
