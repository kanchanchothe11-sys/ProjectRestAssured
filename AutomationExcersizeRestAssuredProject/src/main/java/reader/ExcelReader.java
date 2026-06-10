package reader;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	private Workbook workbook;
	private 	Sheet sheet;
 public ExcelReader(String path,String sheetName) {

	 try {
		FileInputStream fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		 sheet=workbook.getSheet(sheetName);


	 } catch (FileNotFoundException e) {
		e.printStackTrace();
	 } catch (IOException e) {
		e.printStackTrace();
	}
 }
	 public Map<String,String> getRowData(int rowNum){

		 Map<String ,String> data=new HashMap<>();
		               Row header=sheet.getRow(0);
		               Row row=sheet.getRow(rowNum);

		               for(int i=0;i<header.getLastCellNum();i++) {

		            	   String key=header.getCell(i).toString();
		            	   String value=row.getCell(i).toString();
		            	   data.put(key, value);

		               }
		           return data;
	 }


 }

