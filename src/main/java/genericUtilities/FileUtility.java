package genericUtilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;



/**
*This class consists of generic methods related to the file realted operations like property file,excel file
*@author Prudhvi B
*/


public class FileUtility {

	 static String filePath = "C:\\EclipseFolder\\ERP_DomainE2E_Automation\\ERP_E2E.xlsx";
	 
	/**
	 * This method will read the data from the property file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String readDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		Properties p = new Properties();
		p.load(fis);
		return p.getProperty(key);
	}
	
	/**
	 * This method will help to read the data from the excel data
	 * @param row
	 * @param cell
	 * @param sheetName
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readDataFromExcelFile(String sheetName,int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(filePath);
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sheet = wb.getSheet(sheetName);
//		Row r = sheet.getRow(row);
//		return r.getCell(cell).toString();
		
		return WorkbookFactory.create(fis).getSheet(sheetName).getRow(row).getCell(cell).toString();
	}
	
	public String readMultipleDataFromExcelFile(String sheetName,int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(filePath);
		Workbook wb = WorkbookFactory.create(fis);
		 return wb.getSheet(sheetName).getRow(row).getCell(cell).toString();
//		 List<String> l = new List<>();
		 
	}
		
		 public Object[][] readMultiDataFromExcel(int rows, int col,String sheet) throws EncryptedDocumentException, IOException{
			 FileInputStream fis1 = new FileInputStream(filePath);
			 Object[][] data = new Object[rows][col];
			 Workbook workb = WorkbookFactory.create(fis1);
			 for(int i=0;i<rows;i++) {
				 for(int j=0;j<col;j++) {
					data[i][j] = workb.getSheet(sheet).getRow(rows).getCell(col).toString();
				 }
			 }
			 return data;
		 }
		 
		 public  void writeToExcel(String sheetName, int rowIndex, int columnIndex, String data) {
		        try (FileInputStream fis = new FileInputStream(filePath);
		             Workbook workbook = new XSSFWorkbook(fis)) {

		            Sheet sheet = workbook.getSheet(sheetName);
		            if (sheet == null) {
		                sheet = workbook.createSheet(sheetName); // create sheet if not exists
		            }

		            Row row = sheet.getRow(rowIndex);
		            if (row == null) {
		                row = sheet.createRow(rowIndex); // create row if not exists
		            }

		            Cell cell = row.getCell(columnIndex);
		            if (cell == null) {
		                cell = row.createCell(columnIndex); // create cell if not exists
		            }

		            cell.setCellValue(data); // set the data

		            // Write changes back to the file
		            try (FileOutputStream fos = new FileOutputStream(filePath)) {
		                workbook.write(fos);
		            }

		            System.out.println("Data written successfully to sheet: " + sheetName);

		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }

	
}
