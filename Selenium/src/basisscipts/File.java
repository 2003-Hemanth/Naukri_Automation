package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File {

	public static void main(String[] args) throws InterruptedException {
	   WebDriver driver=new ChromeDriver();
	   driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
	   Thread.sleep(2000);
	  WebElement ele= driver.findElement(By.id("resume"));
	  ele.sendKeys("C:\\Users\\HEMANTH\\OneDrive\\Desktop\\Hemanth K C SSP.pdf");

	}

}
