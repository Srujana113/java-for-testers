package java_for_testers;

public class PrimeFlag {

	public static void main(String[] args) {
		boolean isPrime=true;
		int num = 200;
		if (num <= 1) {
			System.out.println(num + " is not a prime number");
			return;
		}
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				isPrime=false;
				break;
			}
		}
		if(isPrime) {
			System.out.println(num + " is a Prime number");
		}else {
			System.out.println(num + " is not a Prime number");
		}
	}

}
