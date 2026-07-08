package basisscipts;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleCureentURL {

	public static void main(String[] args) {
		  WebDriver driver=new ChromeDriver();
		  driver.navigate().to("https://www.flipkart.com");
		 String t= driver.getTitle();
		  System.out.println("The title of the application \t"+t);
		  String c=driver.getCurrentUrl();
		  System.out.println("The Current UrL of the Page \t"+c);
		  
		String pageSource = driver.getPageSource();
		   System.out.println("the page source is \t"+pageSource);
		  driver.quit();

	}

}
