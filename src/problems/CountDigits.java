package problems;

public class CountDigits {

	public static void main(String[] args) {
		int[] tests = {12345, 7, 0, 100, -908};
		for (int t : tests) System.out.println(t + " → " + count_dig(t));
	}

	public static int count_dig(int n) {
		if (n == 0) return 1;
		int count = 0;
		n = Math.abs(n);
		while (n > 0) {
			count++;
			n=n/10;
		}
		return count;
	}

}
