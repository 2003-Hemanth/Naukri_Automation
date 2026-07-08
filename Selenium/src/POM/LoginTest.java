package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://demoapps.qspiders.com/ui/login");
		 LoginPage lp=new LoginPage(driver);
		 lp.enterusn("hema@gmail.com");
		 lp.enterupsw("ABC");
		 Thread.sleep(2000);
		 lp.enterusn("hema@gmail.com");
		 lp.enterupsw("ABC");
		 lp.ClickLogin();

	}

}
