package java_for_testers;

public class Factorial {
	public static void main(String[] args) {
		long fact=1;
		int num=20;
		for(int i=num;i>0;i--) {
			fact=fact*i;
		}
		System.out.println("factorial of the given number "+fact);
	}

}
