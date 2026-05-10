package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CellMethods {
	public void cellMethods() throws IOException {
		FileInputStream fis = new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		System.out.println(wb.getSheet("login").getRow(1).getCell(0).getRowIndex());
		System.out.println(wb.getSheet("login").getRow(1).getCell(0).getColumnIndex());
		System.out.println(wb.getSheet("login").getRow(1).getCell(0).getAddress());
	}

}
