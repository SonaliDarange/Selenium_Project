package com.practice;
	
	import java.io.File;
	import java.io.FileInputStream;
	import java.util.Iterator;

	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;


	public class ReadDataFromExcel {
		public static void main(String[] args) {
			//Create the object of the file class
			File file = new File("C:\\Users\\arshs\\OneDrive\\Desktop\\Selenium\\demoapptestcase.xlsx");
			//To ensure of the file is unavailable in  the specified location
			//The Exception is properly handled
			try {
				Workbook wb = WorkbookFactory.create(new FileInputStream(file));
				 Sheet sh = wb.getSheet("CustomerDetails");
				 DataFormatter format = new DataFormatter();
				//String name = sh.getRow(2).getCell(1).getStringCellValue();
				for (Row rw : sh) {
					Cell cl = rw.getCell(2);
			
						String data = format.formatCellValue(cl);
						System.out.println(data);
					
					}
					
				
				
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}

	}


