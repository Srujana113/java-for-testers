package java_for_testers;

public class LoginPage extends BasePage {
	
	LoginPage(Browser browser) {
		super(browser);
	}

	private String username, password;
	public void login(String user, String pass) {
		if(user.isEmpty()||pass.isEmpty()) {
			System.out.println("Please provide valid inputs");
		}else {
			System.out.println("Logging in as "+user);
		}
	}
	@Override String getPageName() {
		return "Login Page";
	}
}
