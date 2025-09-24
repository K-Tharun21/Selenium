package DataDrivenTesting;

import java.io.FileInputStream;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, Exception {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\THARUN\\Desktop\\~$Book1.xlsx");
		
		//Fetch the workbook
		Workbook l = WorkbookFactory.create(fis);
		
		Sheet k = l.getSheet("data");
		
		for (int i = 0; i < k.getLastRowNum(); i++) {
			for (int j = 0; j <= k.getRow(i).getLastCellNum(); j++) {
				String data = k.getRow(i).getCell(j).tpstringmg
			}
			
		}
		
	}
}
