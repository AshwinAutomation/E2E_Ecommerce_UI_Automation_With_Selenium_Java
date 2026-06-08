package com.qa.opencarts.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	public FileInputStream fi;
	public Workbook wb;
	public Sheet ws;
	public Row row;
	public Cell cell;
	public FileOutputStream fo;
	public CellStyle style;
	public static Cell excelCell;

	public final String TEST_DATA_SHEET_PATH = System.getProperty("user.dir") + "/src/test/resources/Testdata/OpencartTestData.xlsx";
	

	
	public Object[][] getTestData(String xlsheet) {
		Object[][] data = null;
		try {
			FileInputStream fi = new FileInputStream(TEST_DATA_SHEET_PATH);
			wb = new XSSFWorkbook(fi);
			ws = wb.getSheet(xlsheet);
			data = new Object[ws.getLastRowNum()][ws.getRow(0).getLastCellNum()];
			 DataFormatter formatter = new DataFormatter();
			for (int i = 0; i < ws.getLastRowNum(); i++) {

				for (int j = 0; j < ws.getRow(0).getLastCellNum(); j++) {
					data[i][j] =   formatter.formatCellValue(ws.getRow(i + 1).getCell(j));
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (EncryptedDocumentException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return data;
	}

	public int getRowCount(String xlfile, String xlsheet) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		int rowcount = ws.getLastRowNum();
		wb.close();
		fi.close();
		return rowcount;
	}

	public int getCellCount(String xlfile, String xlsheet, int rownum) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		int cellcount = row.getLastCellNum();
		wb.close();
		fi.close();
		return cellcount;
	}

	public String getCellData(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		String data;
		try {
			data = cell.getStringCellValue();
		} catch (Exception e) {
			data = "";
		}
		wb.close();
		fi.close();
		return data;
	}

	public Integer getCellNumericData(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		Integer data = null;
		try {

			data = Integer.valueOf((int) cell.getNumericCellValue());
		} catch (Exception e) {
			// data = "";
		}
		wb.close();
		fi.close();
		return data;
	}

	public void setCellData(String xlfile, String xlsheet, int rownum, int colnum, String data) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		cell = row.createCell(colnum);
		cell.setCellValue(data);
		fo = new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}

	public void fillGreenColor(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		cell.setCellStyle(style);
		fo = new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}

	public void fillRedColor(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		// style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		fo = new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}

	public void setCellDatas(String xlfile, String xlsheet, int rownum, int colnum, String requestId)
			throws IOException, InterruptedException {
		System.out.println("inside setCellDatas");
		String idvalue = null;
		System.out.println("data insert in excel :" + requestId);// 18937
		fi = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlsheet);
		row = ws.getRow(rownum);
		if (excelCell == null) {
			excelCell = row.createCell(colnum);
			System.out.println("inside if");
			Thread.sleep(6000);
			excelCell.setCellValue(requestId);
			idvalue = excelCell.getStringCellValue();
			Thread.sleep(4000);
			System.out.println("data :" + idvalue);
			FileOutputStream fo1 = new FileOutputStream(xlfile);
			wb.write(fo1);
			System.out.println("print cell value :" + excelCell.getStringCellValue());// 18936
			// idvalue=cell.getStringCellValue();
			Thread.sleep(2000);
		} else {
			Cell excelCell1 = row.createCell(colnum);
			System.out.println("inside else");
			System.out.println("inside else print cell value :" + excelCell.getStringCellValue());
			excelCell1.setCellValue(excelCell.getStringCellValue() + "/" + requestId);
			System.out.println("print cell value :" + excelCell1.getStringCellValue());
			FileOutputStream fo2 = new FileOutputStream(xlfile);
			wb.write(fo2);
			excelCell = excelCell1;
			System.out.println("print cell value :" + excelCell.getStringCellValue());
		}
		idvalue = excelCell.getStringCellValue();
		System.out.println("print cell value end :" + excelCell.getStringCellValue());
	}

	
}
