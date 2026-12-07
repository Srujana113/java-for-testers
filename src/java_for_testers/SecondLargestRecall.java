package java_for_testers;

public class SecondLargestRecall {

	public static void main(String[] args) {
		int[] a={-3, -7, -1};
		System.out.println(secondLargest(a));
	}
	public static int secondLargest(int[] arr) {
		int largest=arr[0];
		int seclar=Integer.MIN_VALUE;
		if(arr.length<2) {return -1;}
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				seclar=largest;
				largest=arr[i];
			}
			else if(arr[i]!=largest && arr[i]>seclar) {
				seclar=arr[i];
			}
		}
		return seclar;
	}
}
