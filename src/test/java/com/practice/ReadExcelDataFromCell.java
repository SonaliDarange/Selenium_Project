
	package com.practice;

	import java.io.File;
	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class ReadExcelDataFromCell {
		public static void main(String[] args) throws EncryptedDocumentException, IOException {
			//Create object file
			File file = new File("C:\\Users\\arshs\\OneDrive\\Desktop\\Selenium\\demoapptestcase.xlsx");
			FileInputStream  fis = new FileInputStream(file);
			//To open a Workbook by the compiler
			Workbook wb = WorkbookFactory.create(fis);
			//open sheet 
		    Sheet sh = wb.getSheet("CustomerDetails");
			//Access a row
		    Row rh = sh.getRow(1);
		    //Access a cell
		    Cell cellValue1 = rh.getCell(1);
		    Cell cellValue2 = rh.getCell(2);
		    Cell cellValue3 = rh.getCell(3);

		    //Fetch the value of the cell as String
		    String customerName = cellValue1.getStringCellValue();
		    double customerContect = cellValue2.getNumericCellValue();
		    String customerAddress = cellValue3.getStringCellValue();
		   
		    System.out.println(customerName);
		    System.out.println(customerContect);
		    System.out.println(customerAddress);
		    //close the opened workbook
		    wb.close();
		    
			
		}

	}


