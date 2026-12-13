package problems;

public class PrimeFast {

	public static void main(String[] args) {
		int[] nums = { 2, 3, 4, 9, 25, 29, 97, 1, 0, -7 };
		for (int t : nums)
			System.out.println(t + "->" + isPrime(t));
	}

	public static boolean isPrime(int n) {
		if (n <= 1)return false;
		for (int i = 2; i * i <= n; i++) { // instead of i < n
			if (n % i == 0)return false;
		}
		return true;
	}

}
