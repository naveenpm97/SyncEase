package orderEase.scm.genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String toReadDataFromPropertyFile(String key) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/main/resources/scm_commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	public String toReadDataFromExcelFile(String sh, int rownum, int cellnum) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/ScmTestData.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		String data = wb.getSheet(sh).getRow(rownum).getCell(cellnum).getStringCellValue();
		wb.close();
		return data;
		
	}

	public void toWriteDataBackToExcelFile(String sh, int rownum, int cellnum,String data) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/ScmTestData.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		wb.getSheet(sh).getRow(rownum).createCell(cellnum).setCellValue(data);
		FileOutputStream fos = new FileOutputStream("");
		wb.write(fos);
		wb.close();
	}
	
	public int toGetLastRowNum(String sh, int rownum, int cellnum,String data) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/ScmTestData.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		int rowValue = wb.getSheet(sh).getLastRowNum();
		wb.close();
		return rowValue;
	}
}
