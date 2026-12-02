package java_for_testers;

public class Primev1 {
	public static void main(String[] args) {
		int count = 0;
		int num = 9;
		if (num <= 1) {
			System.out.println(num + " is not a prime number");
			return;
		}
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {

				count++;
				break;
			}
		}
		if (count > 0) {
			System.out.println(num + " is not a Prime number");
		} else {
			System.out.println(num + " is a Prime number");
		}

	}

}
