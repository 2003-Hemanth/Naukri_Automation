package basisscipts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
		WebElement lntf=driver.findElement(By.xpath("// input[@name='last_name']"));
		String tagname=lntf.getTagName();
		System.out.println("tagname is"+ tagname);
		String attribute=lntf.getAttribute("name");
		System.out.println(" attribute name is"+ attribute);
		String texte=lntf.getText();
		System.out.println(" The element text is"+ texte);
		driver.quit();
		
		
		
		

	}

}
