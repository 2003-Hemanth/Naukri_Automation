package basisscipts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinksFlipKart {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://www.flipkart.com/");
		 List<WebElement> links=driver.findElements(By.xpath("//a"));
		 for (WebElement link : links) {
	            String url = link.getAttribute("href");
	            System.out.println(url);
	        }

	}

}
