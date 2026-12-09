package java_for_testers;

public class FirefoxBrowser implements Browser {
	public void open(String url) {
		System.out.println("firefox opening...."+url);
	}

	@Override
	public void close() {
		System.out.println("firefox closing....");
		
	}
}
