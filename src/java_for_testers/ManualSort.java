package java_for_testers;

import java.util.Arrays;

public class ManualSort {

	public static void main(String[] args) {
		int[] a= {-2,8,0};
		System.out.println("The given array is "+Arrays.toString(a));
		sort(a);
		System.out.println("Sorted array is " + Arrays.toString(a));
	}
	public static void sort(int[] arr) {
		int temp;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
	}
}
