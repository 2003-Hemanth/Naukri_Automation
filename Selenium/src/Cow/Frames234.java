package Cow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames234 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		 driver.get("file:///C:/Users/HEMANTH/Downloads/frame3.html");
		WebElement usntf= driver.findElement(By.id("usn"));
		usntf.sendKeys("hemanth");
		WebDriver frame1= driver.switchTo().frame("f1");
		WebElement pswtf = frame1.findElement(By.id("psw"));
		pswtf.sendKeys("1258");
		 WebElement frame2add = frame1.findElement(By.xpath("//iframe[@id='f2']"));
		 WebDriver frame2 = driver.switchTo().frame( frame2add);
		            WebElement emailtf = frame2.findElement(By.id("email"));
		 emailtf.sendKeys("hema");
		

	}

}
