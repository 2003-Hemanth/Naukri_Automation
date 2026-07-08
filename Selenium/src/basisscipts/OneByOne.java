package basisscipts;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OneByOne {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
        Thread.sleep(2000);
          WebElement ele=driver.findElement(By.xpath("//button[.='Shop Now']"));
          ele.click();
          Set<String> All = driver.getWindowHandles();
          Iterator<String> al = All.iterator();
           String tab1=al.next();
           WebDriver parent=driver.switchTo().window(tab1);
           System.out.println(parent.getTitle());
           String tab2=al.next();
           WebDriver a=driver.switchTo().window(tab2);
           System.out.println(parent.getTitle());
           String tab3=al.next();
           WebDriver b=driver.switchTo().window(tab3);
           System.out.println(parent.getTitle());
           String tab4=al.next();
           WebDriver c=driver.switchTo().window(tab4);
           System.out.println(parent.getTitle());

	}

}
