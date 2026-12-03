package java_for_testers;

public class RemoveDuplicates {

	public static void main(String[] args) {
		String original="eboowEle".toLowerCase();
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<original.length();i++) {
			char ch=original.charAt(i);
			if(sb.indexOf(String.valueOf(ch))==-1) {
				sb.append(ch);
			}
		}
		String res=sb.toString();
		System.out.println("after removing duplicates of given string "+res);
	}
}
