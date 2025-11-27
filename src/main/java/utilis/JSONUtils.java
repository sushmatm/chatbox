package utilis;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONUtils {
	
	public static List<Map<String,Object>> readJson(String filePath){
		
		ObjectMapper mapper = new ObjectMapper();
		try {
			return mapper.readValue(new File(filePath), List.class);
		} catch (Exception e) {
			// TODO Auto-generated catch block
            throw new RuntimeException("Error reading JSON :: " + e.getMessage());
		} 
	}

}
