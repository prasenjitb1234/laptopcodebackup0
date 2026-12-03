package coreUtilities.utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.Iterator;

public class FileOperations {
	public JSONParser jsonParser;
	public JSONObject jsonObject;
	public Fillo fillo;
	public Connection connection;
	public Properties properties;

	/**
	 * This method is useful to read the excel sheet based on the Filename and sheet
	 * name. It'll return the values for the respective sheet in {@link Map} where
	 * the first column name as a key and the value as per the value entered in
	 * econd column.
	 * 
	 * @param excelFilePath - {@link String} excel sheet location
	 * @param sheetName     - {@link String} Sheet name to read the excel
	 * @return {@link Map}
	 * @throws Exception
	 */
	public Map<String, String> readExcelPOI(String excelFilePath, String sheetName) throws Exception {
		Map<String, String> dataMap = new HashMap<>();
		FileInputStream fileInputStream = new FileInputStream(new File(excelFilePath));

		Workbook workbook = WorkbookFactory.create(fileInputStream);

		Sheet sheet = workbook.getSheet(sheetName);

		for (Row row : sheet) {
			Cell keyCell = row.getCell(0);
			Cell valueCell = row.getCell(1);

			if (keyCell != null && valueCell != null) {

				if (keyCell.getCellType() != CellType.STRING) {
					keyCell.setCellType(CellType.STRING);
				}
				if (valueCell.getCellType() != CellType.STRING) {
					valueCell.setCellType(CellType.STRING);
				}
				dataMap.put(keyCell.getStringCellValue(), valueCell.getStringCellValue());
			}
		}
		workbook.close();
		fileInputStream.close();

		return dataMap;
	} }