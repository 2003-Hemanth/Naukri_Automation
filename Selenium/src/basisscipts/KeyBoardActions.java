package basisscipts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:////c:/Users/Admin/Desktop/Automation_2_30/Practicepage.html");
		WebElement e=driver.findElement(By.id("usn"));
		WebElement p=driver.findElement(By.name("pswf"));
		Actions a=new Actions(driver);
		a.keyDown(e, Keys.CONTROL).sendKeys("a").pause(Duration.ofSeconds(3)).sendKeys("x").perform();
		a.keyDown(p,Keys.CONTROL).sendKeys("v").perform();
		

	}

}
