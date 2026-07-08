package basisscipts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/HEMANTH/Downloads/Fruits.html");
		WebElement n=driver.findElement(By.id("new"));
		Select s=new Select(n);
		s.selectByContainsVisibleText("Bana");
		s.selectByVisibleText("Mango");
		WebElement f=s.getFirstSelectedOption();
		String ft=f.getText();
       System.out.println("The first selected Text is:\t"+ft);
      List<WebElement> ag=s.getAllSelectedOptions();
      for(WebElement option:ag) {
          System.out.println(option.getText());
        List< WebElement> yt=s.getOptions();
        for(WebElement p:yt) {
        	System.out.println(p.getText());//Apple
        	
       }
      }
      driver.quit();

	}

}
