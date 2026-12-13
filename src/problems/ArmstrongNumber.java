package problems;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int[] nums= {153, 9474, 7, 0, 121, 100, -153};
		for(int t:nums)System.out.println(t+" armstrong_check gives "+arm_num(t));

	}
	public static boolean arm_num(int n) {
		int count=0;
		int sum=0;
		int original=n;
		if(n<0) return false;
		while(n>0) {
			count++;
			n=n/10;
		}
		n=original;
		while(n>0) {
			int rem=n%10;
			sum=sum+(int)Math.pow(rem, count);
			n=n/10;
		}
		return original==sum;
	}

}
