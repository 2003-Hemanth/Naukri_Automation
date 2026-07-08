package Mantralaya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Monday {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.isro.gov.in/");
		 WebElement pop = driver.findElement(By.xpath("//button[@class='lang-card_lang card-english_lang']"));
		 pop.click();
		 WebElement ele = driver.findElement(By.xpath("//span[text()='About']"));
		 ele.click();
		//Select s = new Select(ele);
		//s.selectByVisibleText("Profile");
		 WebElement h = driver.findElement(By.linkText("Profile"));
		 h.click();

	}

}
