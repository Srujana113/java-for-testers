package java_for_testers;

public class BankAccount {
	private String accountNumber;
	private String holderName;
	private double balance;
	BankAccount(String accountNumber,String holderName){
		this.accountNumber = accountNumber;
		this.holderName = holderName;
	}
	public String getAccountNumber() { return accountNumber; }
	public String getHolderName() { return holderName; }
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount){
		if(amount<=0) {
			System.out.println("Invalid amount");
			return;
		}
		balance=balance+amount;
	}
	public void withdraw(double amount){
		if (amount <= 0) { System.out.println("Invalid amount"); return; }
		if (amount > balance) { System.out.println("Insufficient balance"); return; }
		balance = balance - amount;
	}
}