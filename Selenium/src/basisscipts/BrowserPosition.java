package basisscipts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserPosition {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		Point position=driver.manage().window().getPosition();
		System.out.println("the position of browser is\t"+position);
		int x=position.getX();
		int y=position.getY();
		System.out.println("the position  X of browser is\t"+x);
		System.out.println("the position  Y of browser is\t"+ y);
		driver.quit();

	}

}
