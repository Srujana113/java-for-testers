package java_for_testers;

public class TestDataValidator {
	static void validateUser(String username, int age) throws InvalidTestDataException{
		if(username == null || username.isEmpty()) {
			throw new InvalidTestDataException("Username is empty");
		}else if(age < 18 || age > 60){
			throw new InvalidTestDataException("Invalid age: " + age);
		}else {
			System.out.println("Valid data: " + username);
		}
	}
	public static void main(String[] args) {
		try {
		    validateUser("Priya", 10);
		} catch (InvalidTestDataException e) {
		    System.out.println("Test data error: " + e.getMessage());
		} finally {
		    System.out.println("Validation done");
		}

	}

}
