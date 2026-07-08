package Mantralaya;

import java.time.Duration;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Friday {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver= new ChromeDriver();
	      driver.get("https://www.youtube.com");
	      //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	      //WebElement ele = driver.findElement(By.name("search_query"));
	      //ele.sendKeys("nindale song");
	      ////ele.submit();
	      //driver.navigate().back();
	      //ele.clear();
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	      WebElement yt = driver.findElement(By.xpath("//yt-formatted-string[text()='Shorts']"));
	      wait.until(ExpectedConditions.visibilityOf(yt));
	      yt.click();
	     
	}

}
