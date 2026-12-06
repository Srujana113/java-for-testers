package java_for_testers;

public class DuplicatesInArray {

	public static void main(String[] args) {
		int[] a = {4,2,7,2,4,9,4};
		printDuplicates(a);
	}
	public static void printDuplicates(int[] arr) {
		String res=" ";
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					if(res.indexOf(" "+arr[i]+" ")==-1) {
						res=res+arr[i]+" ";
					}
				}
			}
		}
		if(res.trim().isEmpty()) {
			System.out.println("No duplicate elements");
		}else {
		System.out.println("duplicates in the given array are "+res.trim());
	}
	}
}
