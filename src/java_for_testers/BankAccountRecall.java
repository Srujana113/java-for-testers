package java_for_testers;

public class BankAccountRecall {
	private double balance;
	private String holderName;
	 BankAccountRecall(String holderName){
		 this.holderName=holderName;
	 }
	public String getHolderName() { return holderName; }
	 public void deposit(int amount){
		 if(amount<=0) {System.out.println("Invalid amount"); return;}
		 balance=balance+amount;
	 }
	 public void withdraw(int amount){
		 if(amount<=0) {System.out.println("Invalid amount");return;}
		 if(amount>balance) {System.out.println("Insufficient amount"); return;}
		 balance=balance-amount;
	 }
	 public double getBalance(){
		 return balance;
	 }
	 
}
