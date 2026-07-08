package Rayaru;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbhiBus {

	public static void main(String[] args) {
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.abhibus.com");
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    WebElement el = driver.findElement(By.xpath("//input[@placeholder='Leaving From']"));
              wait.until(ExpectedConditions.elementToBeClickable(el));
              el.sendKeys("Bangalore");
              wait.until(ExpectedConditions.elementToBeClickable(
            	        By.xpath("//li[contains(.,'Bangalore')]"))).click();
              
              WebElement g = driver.findElement(By.xpath("//input[@placeholder='Going To']"));
              wait.until(ExpectedConditions.elementToBeClickable(g));
              g.sendKeys("Davanagere");
              wait.until(ExpectedConditions.elementToBeClickable(
            	        By.xpath("//li[contains(.,'Davanagere')]"))).click();

              
              /*WebElement t = driver.findElement(By.xpath("//a[text()='Tomorrow']"));
              wait.until(ExpectedConditions.visibilityOf(t));
              t.click();*/
              
              wait.until(ExpectedConditions.elementToBeClickable(
            	        By.xpath("//span[text()='Search']"))).click();

}
}
