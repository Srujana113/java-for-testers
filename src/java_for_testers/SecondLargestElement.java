package java_for_testers;

public class SecondLargestElement {

	public static void main(String[] args) {
	int[] a= {7,7};
	System.out.println(secondLargest(a));
	}
	public static int secondLargest(int[] arr) {
		int largest =arr[0];
		int seclar = Integer.MIN_VALUE;
		if (arr.length < 2) { System.out.println("Need at least 2 elements"); return -1; } 
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				seclar=largest;
				largest=arr[i];
			}
			else if (arr[i] > seclar && arr[i] != largest) {
			    seclar = arr[i];
			}
			if (seclar == Integer.MIN_VALUE) { System.out.println("No second largest"); return -1; }
		}
		return seclar;
		
	}
}

