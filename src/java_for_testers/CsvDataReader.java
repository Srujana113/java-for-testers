package java_for_testers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvDataReader {
	public static List<String[]> readCsv(String path) {
	    List<String[]> rows = new ArrayList<>();
	    try(BufferedReader br=new BufferedReader(new FileReader(path))){
	    	String line=br.readLine();
	    	while((line=br.readLine())!= null) {
	    		if (line.trim().isEmpty()) continue;
	    		String[] cols=line.split(",", -1);
	    		rows.add(cols);
	    	}
	    }catch(IOException e) {
	    	throw new RuntimeException("Cannot read CSV: " + path, e);
	    }
	    return rows;
	}
	public static Object[][] toObjectArray(List<String[]> rows) {
	    Object[][] arr = new Object[rows.size()][];
	    // loop i from 0 to rows.size()-1:
	    //     arr[i] = rows.get(i);
	    for(int i=0;i<=rows.size()-1;i++) {
	    	 arr[i] = rows.get(i);
	    }
	    return arr;
	}
}
