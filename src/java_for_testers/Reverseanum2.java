package java_for_testers;

public class Reverseanum2 {
public static void main(String[] args) {
	int n=7;
	int digit;
	int rev=0;
	while(n>0) {
		digit=n%10;
		rev=rev*10+digit;
		n=n/10;
	}
	System.out.println(rev);
}
}
