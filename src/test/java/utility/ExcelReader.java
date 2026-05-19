package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static String getData(int row, int cell) throws IOException {
		 
		
		FileInputStream fs = new FileInputStream("src\\test\\resources\\testdata\\LoginData.xlsx");
		
		
		Workbook wb = new XSSFWorkbook(fs);
		
		Sheet sheet = wb.getSheet("sheet1");
		
		DataFormatter formater = new DataFormatter();
		
		String value = formater.formatCellValue(sheet.getRow(row).getCell(cell));
		
		wb.close();
		
		return value;
	}
}
