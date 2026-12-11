package java_for_testers;

//import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class WordFrequencyCounter {

	public static void main(String[] args) {
		String text = "the test failed because the test data was wrong".toLowerCase().trim();
		String[] words = text.split("\\s+");
		Map<String, Integer> freq = new LinkedHashMap<>();
		for(int i=0;i<words.length;i++) {
			String word=words[i];
			freq.put(word, freq.getOrDefault(word, 0)+1);
		}
		for(Map.Entry<String,Integer> e:freq.entrySet()){
			System.out.println(e.getKey()+"="+e.getValue());
			}
	}
}
