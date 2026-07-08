package basisscipts;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserSize {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		Dimension size=driver.manage().window().getSize();
		System.out.println("the size of browser is\t"+size);
		int width=size.getWidth();
		int h=size.getHeight();
		System.out.println("the width of browser is\t"+width);
		System.out.println("the height of browser is\t"+h);
		driver.quit();
		
	}

}
