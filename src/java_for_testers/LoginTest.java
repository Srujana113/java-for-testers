package java_for_testers;
//Abstraction   : Browser interface (like WebDriver) - what, not how
//Polymorphism  : Browser browser = new ChromeBrowser() - swap browsers in one line
//Inheritance   : LoginPage extends BasePage - reuses browser + waitForPage()
//Encapsulation : private fields in LoginPage, login() validates input
public class LoginTest {
	public static void main(String[] args) {
		Browser browser = new FirefoxBrowser();      // swap to FirefoxBrowser, nothing else changes
		browser.open("https://example.com");
		LoginPage page = new LoginPage(browser);
		page.waitForPage();
		System.out.println("On: " + page.getPageName());
		page.login("ravi", "secret");
		page.login("", "secret");                   // should be rejected
		browser.close();

	}

}
