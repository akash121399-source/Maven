package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadData {
	@Test
	public void readData() throws IOException {
		FileInputStream fis=new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb=new XSSFWorkbook(fis);
		Sheet sheet = wb.getSheet("login");
		Row row = sheet.getRow(1);
		Cell cell = row.getCell(0);
		
		System.out.println(wb.getSheet("login").getRow(1).getCell(0).getStringCellValue());
	}

}
