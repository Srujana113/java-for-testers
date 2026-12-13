package java_for_testers;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class WordFrequencyRecall {

	public static void main(String[] args) {
		String text="Login test passed login test failed".toLowerCase().trim();
		String[] words=text.split("\\s+");
		Map<String,Integer> map=new LinkedHashMap<>();
		for(int i=0;i<words.length;i++) {
			String word=words[i];
			if(map.containsKey(word)){
				map.put(word, map.get(word)+1);
			}else {
				map.put(word, 1);
			}
		}
		for(Entry<String, Integer> e: map.entrySet()){
			System.out.println(e.getKey()+"="+e.getValue());
		}
		
	}

}
