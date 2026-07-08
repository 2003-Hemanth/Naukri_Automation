package Cow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		 ChromeDriver driver = new ChromeDriver();
		 driver.get("file:///C:/Users/HEMANTH/Downloads/frame3.html");
		WebElement usntf= driver.findElement(By.id("usn"));
		usntf.sendKeys("hemanth");
		WebDriver frame1=driver.switchTo().frame(0);
		WebElement pswtf = frame1.findElement(By.id("psw"));
		pswtf.sendKeys("1234");
		WebDriver frame2 = driver.switchTo().frame(0);
		WebElement emailtf = driver.findElement(By.id("email"));
		emailtf.sendKeys("hema@gmail.com");
		
		driver.switchTo().parentFrame();
		pswtf.clear();
		driver.switchTo().defaultContent();
		usntf.clear();

	}

}
