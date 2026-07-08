package basisscipts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DEMO {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("\"C:\\Users\\HEMANTH\\OneDrive\\Desktop\\First Excel.xlsx\"");
		XSSFWorkbook book= new XSSFWorkbook(fis);
		XSSFSheet sheet=book.getSheet("Sheet1");
		XSSFRow row=sheet.getRow(0);
		XSSFCell  cell= row.getCell(0);
		String value=cell.getStringCellValue();
		System.out.println(value);
		XSSFCell  cell1=row.getCell(1);
		String cell1value=cell1.getStringCellValue();
		System.out.println(cell1);
		System.out.println(cell+"\t"+cell1value);
		book.close();
		fis.close();
	  

	}

}
