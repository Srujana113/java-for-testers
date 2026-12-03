package java_for_testers;

public class Fibonacci {

	public static void main(String[] args) {
		int n=2;
		int a=0;
		int b=1;
		if(n<=0) {
			System.out.println("Not a valid number");
			return;
		}
		if(n==1) {
			System.out.println(a);
			return;
		}
		System.out.print(a+","+b);
		for(int i=1;i<=(n-2);i++) {
			int c=a+b;
			System.out.print(","+c);
			a=b;
			b=c;
		}
	}
}
