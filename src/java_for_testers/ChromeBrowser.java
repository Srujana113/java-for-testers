package java_for_testers;

public class ChromeBrowser implements Browser {
	public void open(String url) {
		System.out.println("Chrome opening...."+url);
	}

	@Override
	public void close() {
		System.out.println("Chrome closing....");
		
	}
}
