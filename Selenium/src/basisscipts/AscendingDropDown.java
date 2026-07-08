package basisscipts;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AscendingDropDown {

	public static void main(String[] args) {
  WebDriver driver=new ChromeDriver();
  driver.get("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
       WebElement drop=driver.findElement(By.id("dropdowm-menu-id"));
       ArrayList<String> list= new ArrayList<String>();
       Select s=new Select(drop);
       List<WebElement> options=s.getOptions();
       
       
    		   for(WebElement option:options) {
                String value=option.getText();
                list.add(value);
                
    			   
    		   }
    		   driver.quit();       

  
	}

}
