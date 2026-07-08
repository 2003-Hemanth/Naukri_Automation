package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.get("file:///C:/Users/HEMANTH/Downloads/Fruits.html");
		WebElement n= driver.findElement(By.id("new"));
		Select s=new Select(n);
		if(s.isMultiple()) {
              System.out.println(" The dropdown is multiple");
			s.selectByIndex(0);
			s.selectByValue("k");
			s.selectByVisibleText("Grapes");
			s.selectByContainsVisibleText("Stra");
			Thread.sleep(3000);
			/*s.deselectByIndex(2);
			s.deselectByValue("i");
			s.deselectByVisibleText("Banana");
			s.deSelectByContainsVisibleText("App");*/
			s.deselectAll();
		}
		else {
			 System.out.println(" The dropdown is sigle");
			
		}
		Thread.sleep(3000);
		driver.quit();
		
		 

	}

}
