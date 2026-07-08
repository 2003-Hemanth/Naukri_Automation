package Mantralaya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Linkdein {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.naukri.com");
		 WebElement ele = driver.findElement(By.id("login_Layer"));
		 ele.click();
		 WebElement email = driver.findElement(By.cssSelector("input[type='text']"));
		email.sendKeys("hemanthkc069@gmail.com");
		 WebElement psw = driver.findElement(By.xpath("//input[@type='password']"));
		 psw.sendKeys("Hemanth@2003");
		 WebElement btn = driver.findElement(By.cssSelector("input[type='submit']"));
	      btn.click();
		 

		 
		 
		
			 
		 }
	}


