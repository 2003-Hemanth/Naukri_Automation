package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	  private WebDriver driver;
		  //Declaration
		final private By usntf=By.id("email");
		final private By pswtf=By.id("password");
		final private By loginbtn=By.xpath("//button[@type='submit']");
   
		
       //Initialization
    public LoginPage(WebDriver driver) {
	    this.driver=driver;
    }
	    
	    //Utilization
	    public void enterusn(String usn) {
	    	 driver.findElement(usntf).sendKeys(usn);
	    }
	    public void enterupsw(String psw) {
	    	 driver.findElement(pswtf).sendKeys(psw);
	    }
	    public void ClickLogin() {
	    	 driver.findElement(loginbtn).click();
	    }
	    
	    
   }



 
