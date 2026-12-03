package java_for_testers;

public class Palindrome {

	public static void main(String[] args) {
		String original="a";
		StringBuilder sb=new StringBuilder(original);
		String rev=sb.reverse().toString();
		System.out.println("Reverse of the given String "+original+" is "+rev);
		if(original.equals(rev)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	}

}
