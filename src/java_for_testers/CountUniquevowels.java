package java_for_testers;

public class CountUniquevowels {

	public static void main(String[] args) {
		String name="racecarA".toLowerCase();
		String res="";
		int count=0;
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<name.length();i++) {
			char ch=name.charAt(i);
			if(sb.indexOf(String.valueOf(ch))==-1) {
				sb.append(ch);
			}
		}
		res=sb.toString();
		System.out.println("The given String is "+name+" ,After removing duplicates the String is "+res);
		for(int i=0;i<res.length();i++) {
			char ch1=res.charAt(i);
			if("aeiou".indexOf(ch1)!=-1) {
				count++;
			}
		}
		System.out.println("Counting the unique no of vowels after removing duplicates is "+count);
	}
}
