package api.utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	String sheetLocation;
	FileInputStream fis;
	Workbook wb;
	int rows;
	int columns;

	ExcelUtility(String sheetLocation) {
		this.sheetLocation = sheetLocation;
	}

	public int getRowCount(String sheetName) {
		try {
			fis = new FileInputStream(sheetLocation);
			wb = WorkbookFactory.create(fis);
			Sheet s = wb.getSheet(sheetName);
			rows = s.getLastRowNum();
			wb.close();
			fis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	public int getColumnCount(String sheetName, int rowNum) {
		try {
			fis = new FileInputStream(sheetLocation);
			wb = WorkbookFactory.create(fis);
			Sheet s = wb.getSheet(sheetName);
			columns = s.getRow(rowNum).getLastCellNum();
			wb.close();
			fis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return columns;
	}

	public String[][] getAllData(String sheetName) {
		String[][] data = null;
		DataFormatter formatter = new DataFormatter();
		try {
			fis = new FileInputStream(sheetLocation);
			wb = WorkbookFactory.create(fis);
			Sheet s = wb.getSheet(sheetName);
			int row = s.getLastRowNum();
			int column = s.getRow(0).getLastCellNum();
			data = new String[row - 1][column];
			for (int i = 0; i < row - 1; i++) {
				for (int j = 0; j < column; j++) {
					data[i][j] = formatter.formatCellValue(s.getRow(i + 1).getCell(j));
				}
			}
			wb.close();
			fis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
}
