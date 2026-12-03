package java_for_testers;

public class StarTriangle {

	public static void main(String[] args) {
		int n=10;
		if(n>0) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		}else {
			System.out.println("Given value "+n+" is not a valid value");
		}
	}

}
