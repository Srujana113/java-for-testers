package java_for_testers;

public abstract class BasePage {
	protected Browser browser;
	abstract String getPageName();
	BasePage(Browser browser){
		this.browser=browser;
	}
	void waitForPage() {
		System.out.println("Waiting for page to load…");
	}
}
