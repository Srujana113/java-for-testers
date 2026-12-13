package java_for_testers;

import java.util.List;

public class CsvDataTest {

	public static void main(String[] args) {
		List<String[]> data = CsvDataReader.readCsv("logindata.csv");
		System.out.println("Rows: " + data.size());
		for (String[] row : data) {
			System.out.println("Login with user=[" + row[0] + "] pass=[" + row[1] + "] → expect " + row[2]);
			if (row[0].isEmpty()) System.out.println("  ⚠ empty username case");
		}
		Object[][] arr = CsvDataReader.toObjectArray(data);
		System.out.println("Rows: " + arr.length + ", first user: " + arr[0][0]);
	}

}
