package basisscipts;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest1 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		 FileInputStream fis=new FileInputStream("./random.properties");
		 Properties prop=new Properties();
		 prop.load(fis);
		 String Url=prop.getProperty("testurl");
		 String USN=prop.getProperty("testUsn");
		 String Psw=prop.getProperty("testpsw");
		 driver.get(Url);
		 WebElement userTf=driver.findElement(By.id("username"));
		 WebElement pswTf=driver.findElement(By.id("password"));
		 WebElement submitbtn=driver.findElement(By.id("submit"));
		 userTf.sendKeys(USN);
		 pswTf.sendKeys(Psw);
		 submitbtn.click();
		 

	}

}
