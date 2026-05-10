package excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WriteData {
	@Test
	public void writeData() throws IOException{
		FileInputStream fis = new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sheet = wb.getSheet("login");
		Row row = sheet.createRow(2);
		Cell cell = row.createCell(0);
		cell.setCellValue("Arpita");
		
		wb.createSheet("Arpita").createRow(0).createCell(0).setCellValue(22);
		FileOutputStream fos = new FileOutputStream("./datafile/testdata.xlsx");
		wb.write(fos);
	}

}
