package basisscipts;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutors {

	public static void main(String[] args) throws InterruptedException {
		 ChromeDriver driver = new ChromeDriver();
		 driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
		 Thread.sleep(2000);
		 JavascriptExecutor js=(JavascriptExecutor)driver;
		 js.executeScript("window.ScrollBy(0,900)");
		 Thread.sleep(2000);
		 js.executeScript("window.ScrollBy(0,-300)");
		 

	}

	
}
