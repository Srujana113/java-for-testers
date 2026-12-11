package java_for_testers;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyCounterStreams {

	public static void main(String[] args) {
		String text = "the test failed because the test data was wrong";
		Map<String, Long> freq = Arrays.stream(text.toLowerCase().trim().split("\\s+"))
		        .collect(Collectors.groupingBy(w -> w, LinkedHashMap::new, Collectors.counting()));
		//freq.forEach((k, v) -> System.out.println(k + "=" + v));
		freq.entrySet().stream()
	    .filter(e -> e.getValue() > 1)
	    .forEach(e -> System.out.println(e.getKey() + "=" + e.getValue()));
	}

}
