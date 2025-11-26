package config;

import java.io.FileInputStream;
import java.util.Map;
import java.util.Properties;
import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigLoader {

	private static Properties prop = new Properties();
	private static Map<String, Object> jsonConfig;
	private static String env;

	static {
		try {
			prop.load(new FileInputStream("src/main/java/config/config.properties"));
			env = prop.getProperty("env", "qa");
			ObjectMapper mapper = new ObjectMapper();
			Map<String, Map<String, Object>> fullConfig = mapper.readValue(new File("src/main/java/config/config.json"),
					Map.class);
			jsonConfig = fullConfig.get(fullConfig);
			if (jsonConfig == null) {
				throw new RuntimeException("Environment not found in config.json: " + env);

			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to load configuration: " + e.getMessage());
		}

	}

	public static String getProperty(String key) {
		return prop.getProperty(key);
	}

	public static String getJson(String key) {
		return jsonConfig.get(key).toString();
	}

	// Get nested JSON keys (e.g., db.host)
	public static String getNested(String parent, String child) {
		Map<String, Object> parentMap = (Map<String, Object>) jsonConfig.get(parent);
		return parentMap.get(child).toString();
	}

	public static String getEnvironment() {
		return env;
	}

}
