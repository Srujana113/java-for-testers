package problems;

public class Palindrome {

	public static void main(String[] args) {
		int[] num= {121,-121,1221,-23,34,10};
		for(int t:num)System.out.println(t+" palindrome_check gives "+palindrome_check(t));

	}
	public static boolean palindrome_check(int n) {
		int rev=0;
		int temp=n;
		if(n<0) return false;
		while(n>0) {
		rev=rev*10+n%10;
		n=n/10;
		}
			return temp==rev;
	}

}
