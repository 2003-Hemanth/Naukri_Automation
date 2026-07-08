package basisscipts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllURL {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
        Thread.sleep(2000);
          WebElement ele=driver.findElement(By.xpath("//button[.='Shop Now']"));
          ele.click();
          String parenttab=driver.getWindowHandle();
               Set<String> Alltabs = driver.getWindowHandles();
               for(String tab:Alltabs) {
            	    WebDriver window=driver.switchTo().window(tab);
            	   String Currrent= driver.getCurrentUrl();
            	   System.out.println(Currrent);
            	   if(!parenttab.equals(tab)) {
            		   window.close();
            	   }
            	   
               }

	}

}
