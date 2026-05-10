package excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadDataArray_WriteExcel_ForLoop {
	@Test
	public void demo() throws IOException {
		List<Object[]>empdata=new ArrayList<>();
		empdata.add(new Object[] {"Emp Id","First Name","Last Name","DOB","Marital Status","Salary"});
		empdata.add(new Object[] {100,"Abjijit","Mohanty","12-02-2000",false,1000000});
		FileInputStream fis=new FileInputStream("./datafile/testdata.xlsx");
		Workbook wb=new XSSFWorkbook(fis);
		Sheet sheet = wb.createSheet("Employee");
		int rownum=0;
		for(Object[]emp:empdata) {
			Row row = sheet.createRow(rownum++);
			int cellnum=0;
			for(Object value:emp) {
				Cell cell = row.createCell(cellnum++);
				if(value instanceof String)
					cell.setCellValue((String)value);
				if(value instanceof Integer)
					cell.setCellValue((Integer)value);
				if(value instanceof Boolean)
					cell.setCellValue((Boolean)value);
				FileOutputStream fos=new FileOutputStream("./datafile/testdata.xlsx");
				wb.write(fos);
			}
		}
	}

}
