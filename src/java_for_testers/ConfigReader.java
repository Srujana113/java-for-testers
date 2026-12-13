package java_for_testers;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private Properties prop = new Properties();

	public ConfigReader(String path) {
		// try-with-resources: open FileInputStream(path), prop.load(fis)
		// catch IOException → throw new RuntimeException("Cannot read config: " + path,
		// e);
		try (FileInputStream fis = new FileInputStream(path)) {
			prop.load(fis);
		} catch (IOException e) {
			throw new RuntimeException("Cannot read config: " + path, e);
		}
	}

	public String get(String key) {
		// read the value
		// if null → throw new RuntimeException("Missing key in config: " + key);
		// else return it
		String value = prop.getProperty(key);
		if (value == null) {
			throw new RuntimeException("Missing key in config: " + key);
		}
		return value;

	}

	public int getInt(String key) {
		// use get(key), then parseInt
		return Integer.parseInt(get(key));
	}
}
