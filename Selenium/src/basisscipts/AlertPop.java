package basisscipts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.xpath("//input[@type='checkbox']"));
		ele.click();
		Thread.sleep(2000);
		WebElement deleButton=driver.findElement(By.id("deleteButton"));
		deleButton.click();
		Thread.sleep(2000);
		Alert pop=driver.switchTo().alert();
		String text=pop.getText();
		System.out.println(text);
		pop.sendKeys("I do not want");
		Thread.sleep(2000);
		//pop.accept();
		pop.dismiss();

	}

}
