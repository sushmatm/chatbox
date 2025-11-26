package utilis;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public static List<Map<String, String>> readExcel(String filePath, String SheetName) {

		List<Map<String, String>> listData = new ArrayList<Map<String, String>>();

		try (FileInputStream fis = new FileInputStream(filePath);

				Workbook book = new XSSFWorkbook(fis)) {
			Sheet sheet = book.getSheet(SheetName);
			Row rowHeader = sheet.getRow(0);
			int colCount = rowHeader.getLastCellNum();

			for (int i = 1; i < sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null)
					continue;
				Map<String, String> map = new HashMap<String, String>();

				for (int j = 0; j < colCount; j++) {
					String key = rowHeader.getCell(j).getStringCellValue().trim();
					Cell cellValue = row.getCell(j);
					map.put(key, cellValue == null ? "" : cellValue.toString().trim());
				}
				listData.add(map);
			}

		}

		catch (Exception e) {
			throw new RuntimeException("Error reading Excel :: " + e.getMessage());
		}

		return listData;

	}

}
