package utilis;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import annotations.ExcelColumn;

public class ExcelMapper {

	public static <T> List<T> mapToPojo(Class<T> clazz, List<Map<String, String>> excelRows) {

		List<T> list = new ArrayList<T>();
		try {

			for (Map<String, String> row : excelRows) {
				T instance = clazz.getDeclaredConstructor().newInstance();
				for (Field field : clazz.getDeclaredFields()) {
					if (field.isAnnotationPresent(ExcelColumn.class)) {
						ExcelColumn annotation = field.getAnnotation(ExcelColumn.class);
						String column = annotation.name();
						if (row.containsKey(column)) {
							field.setAccessible(true);
							field.set(instance, row.get(column));
						}
					}

				}

				list.add(instance);
			}
		}

		catch (Exception e) {
			throw new RuntimeException("Error mapping Excel → POJO :: " + e.getMessage());
		}
		return list;
	}
}
