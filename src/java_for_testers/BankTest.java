package java_for_testers;

public class BankTest {
	public static void main(String[] args) {
		BankAccount acc = new BankAccount("ACC101", "Ravi");
		acc.deposit(5000);
		acc.withdraw(2000);
		System.out.println(acc.getHolderName() + " balance: " + acc.getBalance());   
		acc.deposit(-100);
		acc.withdraw(-500);
		acc.withdraw(10000);
		System.out.println(acc.getBalance());   // must still be 3000.0
		//acc.balance = 99999;  // ← uncomment once to see the error, then comment it back
		//System.out.println(acc.getBalance());
	}
}
