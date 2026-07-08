package basisscipts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\HEMANTH\\OneDrive\\Desktop\\Sample\\Selenoum.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(fis);
		XSSFSheet sheet=book.getSheet("All URL");
		int  last=sheet.getLastRowNum();
		for(int r=0;r<=last;r++) {
			XSSFRow row=sheet.getRow(r);
			XSSFCell cell =row.getCell(0);
			String cellvalue=cell.getStringCellValue();
			System.out.println(r+"\t"+cellvalue);
		}
		book.close();
		fis.close();
	

	}

}
