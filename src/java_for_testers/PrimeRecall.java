package java_for_testers;

public class PrimeRecall {

	public static void main(String[] args) {
		int n=2;
		boolean isPrime=true;
		if(n<=1) {
			System.out.println(n+" is not a prime number");
			return;
		}
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				isPrime=false;
				break;
			}
		}
		if(isPrime) {
			System.out.println(n+" is a Prime number");
		}else {
			System.out.println(n+" is not a Prime number");
		}

	}

}
