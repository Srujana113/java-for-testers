package problems;

public class SumDigits {

	public static void main(String[] args) {
		int[] num= {1234,0,7,-100,-505};
		for(int i:num)System.out.println("For a given number "+i+" sum of the digits is "+sum_dig(i));
	}

	public static int sum_dig(int n) {
		int sum = 0;
		n = Math.abs(n);
		while (n > 0) {
			sum = sum + n % 10;
			n = n / 10;
		}
		return sum;
	}
}
