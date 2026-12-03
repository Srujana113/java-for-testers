package java_for_testers;

public class CountVowels {

	public static void main(String[] args) {
		String name="bowEle".toLowerCase();
		int count=0;
		for(int i=0;i<name.length();i++) {
			char ch=name.charAt(i);
			if("aeiou".indexOf(ch)!=-1) {
				count++;
			}
		}
		System.out.println("count of vowels in given string -"+count);

	}

}
