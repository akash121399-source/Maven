package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class FetchCellData {
	@Test
	public void cellData() throws IOException {
		FileInputStream fis = new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sheet = wb.getSheet("Demo");
		for(int r=0;r<=sheet.getLastRowNum();r++) {
			Row row = sheet.getRow(r);
			for(int c=0;c<row.getLastCellNum();c++) {
				Cell cell = row.getCell(c);
				switch(cell.getCellType()) {
				case STRING:System.out.println(cell.getStringCellValue());break;
				case BOOLEAN:System.out.println(cell.getBooleanCellValue());break;
				case NUMERIC:System.out.println(cell.getNumericCellValue());break;
				}
				System.out.println("");
			}
			System.out.println();
		}
		wb.close();
	}

}
