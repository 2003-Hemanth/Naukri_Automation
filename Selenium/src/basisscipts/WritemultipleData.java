package basisscipts;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WritemultipleData {

	public static void main(String[] args) throws InterruptedException, IOException {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://www.amazon.in");
		 Thread.sleep(2000);
		 List<WebElement> links=driver.findElements(By.xpath("//a"));
		 int noOfLinks=links.size();
		 XSSFWorkbook book=new XSSFWorkbook();
		 XSSFSheet sheet=book.createSheet("All URL");
		 for(int i=0;i<noOfLinks;i++) {
			 XSSFRow row=sheet.createRow(i);
			 XSSFCell cell=row.createCell(0);
			 WebElement link =links.get(i);
			 String url=link.getAttribute("href");
			 cell.setCellValue(url);
		 }
		 FileOutputStream fos=new FileOutputStream("C:\\Users\\HEMANTH\\OneDrive\\Desktop\\Sample\\Selenoum.xlsx");
		 book.write(fos);
		 book.close();
		 fos.close();
		 driver.quit();

		
		 

	}

}
