package tests;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class RowCountCellCount {
	@Test
	public void rowcellCount() throws IOException {
		FileInputStream fis = new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sheet = wb.getSheet("login");
		
		// row count
		int rowcount = sheet.getLastRowNum();
		System.out.println(rowcount);
		
		// cell count
		for(int i=0;i<=sheet.getLastRowNum();i++) {
			short cellcount = sheet.getRow(i).getLastCellNum();
			System.out.println("number of cell in"+i+"row is :" +cellcount);
		}
	}

}
