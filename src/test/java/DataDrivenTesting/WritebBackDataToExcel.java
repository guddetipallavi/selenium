package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritebBackDataToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//Convert physical file to java object
				FileInputStream fis = new FileInputStream("C:\\Users\\pallavi\\OneDrive\\Desktop\\Testdata.xlsx");
				
				//Fetch the workbook
				Workbook wb = WorkbookFactory.create(fis);
				
				//Fetch the sheet
				Sheet sh = wb.getSheet("Sheet1");
				
				//Fetch the row
				Row r = sh.getRow(1);
				
				//Fetch the cell
				Cell c = r.createCell(2);
				c.setCellValue("selenium");
				
				FileOutputStream fos = new FileOutputStream("C:\\Users\\pallavi\\OneDrive\\Desktop\\Testdata.xlsx");
				wb.write(fos);
				
				wb.close();
				

	}

}
