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

public class WriteDataCopy {
	 @Test
	    public void writeData() throws IOException {

	        FileInputStream fis = new FileInputStream("./datafile/testdata.xlsx");
	        Workbook wb = new XSSFWorkbook(fis);

	        Sheet sheet = (Sheet) wb.getSheet("login");

	        // Check if row exists, else create
	        Row row = ((org.apache.poi.ss.usermodel.Sheet) sheet).getRow(2);
	        if (row == null) {
	            row = ((org.apache.poi.ss.usermodel.Sheet) sheet).createRow(2);
	        }

	        // Check if cell exists, else create
	        Cell cell = (Cell) row.getCell(0);
	        if (cell == null) {
	            cell = (Cell) row.createCell(0);
	        }

	        ((org.apache.poi.ss.usermodel.Cell) cell).setCellValue("Arpita");

	        // Check if sheet already exists before creating
	        Sheet newSheet = (Sheet) wb.getSheet("arpita");
	        if (newSheet == null) {
	            newSheet = (Sheet) wb.createSheet("arpita");
	        }

	        Row newRow = ((org.apache.poi.ss.usermodel.Sheet) newSheet).getRow(0);
	        if (newRow == null) {
	            newRow = ((org.apache.poi.ss.usermodel.Sheet) newSheet).createRow(0);
	        }

	        Cell newCell = (Cell) newRow.getCell(0);
	        if (newCell == null) {
	            newCell = (Cell) newRow.createCell(0);
	        }

	        ((org.apache.poi.ss.usermodel.Cell) newCell).setCellValue(22);

	        fis.close(); // close input stream before writing

	        FileOutputStream fos = new FileOutputStream("./datafile/testdata.xlsx");
	        wb.write(fos);

	        fos.close();
	        wb.close();
	    }

}
