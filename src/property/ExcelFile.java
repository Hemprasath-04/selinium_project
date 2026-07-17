package property;

import java.io.FileInputStream;
import java.io.FileNotFoundException;




public class ExcelFile {
	
	public static void main(String[] args) throws FileNotFoundException {
		
		FileInputStream f= new FileInputStream("./newfolder/TestData.xlsx");
		Workbook web=WorkbookFactory.create(f);
		String value=web.getSheet("Sheet").getRow(1).getCell(1).getStringCellValue();
		System.out.println(value);
		
	}

}
