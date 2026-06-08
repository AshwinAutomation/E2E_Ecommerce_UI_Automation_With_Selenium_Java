package com.qa.opencarts.utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CsvUtil {


	public final String TEST_DATA_SHEET_PATH = System.getProperty("user.dir") + "/src/test/resources/Testdata/";
	
	private List<String[]> rows ;
	
	CSVReader reader;
	
	public Object[][] csvData(String csvName) {
		String csvFile = TEST_DATA_SHEET_PATH + csvName + ".csv" ;
		try {
			reader = new CSVReader(new FileReader(csvFile));
			rows = reader.readAll();
			reader.close();
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (CsvException e) {
			e.printStackTrace();
		}
		
		Object[][] data = new CSVReader[rows.size()][];
		for (int i = 0; i < rows.size(); i++) {
			data[i] = rows.get(i);
		}
		
		return data;
	}
}
