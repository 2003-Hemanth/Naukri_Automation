package Mantralaya;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hackerrank.com");
		 //WebElement ele = driver.findElement(By.xpath("//span[text()='Arithmetic Aptitude']"));
		//WebElement ele = driver.findElement(By.linkText("Arithmetic Aptitude"));
		WebElement btn = driver.findElement(By.xpath("//a[text()='Start a free trial']"));
		//Alert popup = driver.switchTo().alert();
		//String text = popup.getText();
		//popup.accept();
		 //ele.click();
		 btn.click();
	     WebElement first = driver.findElement(By.id("first_name"));
	     first.sendKeys("Mokshith");
	     WebElement last = driver.findElement(By.id("last_name"));
	     last.sendKeys("nakshatra");
	     WebElement email = driver.findElement(By.id("email"));
	     email.sendKeys("mokshi234@gmail.com");
	     WebElement sign = driver.findElement(By.xpath("//button[text()='Sign up']"));
	     sign.click();
	     Thread.sleep(100000);
	     driver.quit();
	}

}
