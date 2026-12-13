package java_for_testers;



public class ConfigTest {

	public static void main(String[] args) {
		ConfigReader config = new ConfigReader("config.properties");
		System.out.println(config.get("url"));
		System.out.println(config.get("browser"));
		System.out.println(config.getInt("timeout") * 1000 + " ms");

	}

}
