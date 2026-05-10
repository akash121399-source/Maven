package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {
	public static Object[][]getData(String path, String SheetName) throws IOException{
		FileInputStream fis = new FileInputStream("C:/Users/Akash/Desktop/testdata.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sheet = wb.getSheet("Demo");
		int rows = sheet.getLastRowNum();
		int cols = sheet.getRow(0).getLastCellNum();
		Object[][]data = new Object[rows][cols];
		for(int r=1; r<=rows; r++) {
			for(int c=0; c<cols; c++) {
				data[r-1][c]=sheet.getRow(r).getCell(c).toString();
			}
		}
		wb.close();
		return data;
	}

}
