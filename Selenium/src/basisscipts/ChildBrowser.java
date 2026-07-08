package basisscipts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildBrowser {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
        Thread.sleep(2000);
          WebElement ele=driver.findElement(By.xpath("//button[.='Shop Now']"));
          ele.click();
         Set<String> tabadress = driver.getWindowHandles();
         for(String tabs:tabadress) {
        	WebDriver window=driver.switchTo().window(tabs);
        	  String title=window.getTitle();
        	  System.out.println(title);
        	  window.close();
         }
        			  
        	 
         
	}

}
