package basisscipts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.errorprone.annotations.ThreadSafe;

public class BrowserActions {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver= new ChromeDriver();
		 driver.get("https://www.Instagram.com");
		 Thread.sleep(5000);
		 driver.quit();

	}

}
