package basisscipts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/slider?sublist=0");
		Actions a=new Actions(driver);
		WebElement slider=driver.findElement(By.id("slide"));
		a.clickAndHold(slider).pause(Duration.ofSeconds(3)).moveByOffset(100,0).perform();

	}

}
