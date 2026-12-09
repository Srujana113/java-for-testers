package java_for_testers;

public class BankTestRecall {
	public static void main(String[] args) {
		BankAccountRecall br=new BankAccountRecall("Ravi");
		br.deposit(5000);
		br.withdraw(2000);
		System.out.println(br.getHolderName()+" has "+br.getBalance());
		br.deposit(-100);
		br.withdraw(-500);
		br.withdraw(10000);
		System.out.println(br.getHolderName()+" has "+br.getBalance());
	}

}
