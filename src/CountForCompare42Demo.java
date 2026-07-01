import java.util.List;

public class CountForCompare42Demo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream", "Map", "Lambda");

		int forCount = 0;
		for (String word : words) {
			if (word.length() >= 5) {
				forCount++;
			}
		}
		System.out.println("for 文: " + forCount);

		long streamCount = words.stream()
				.filter(word -> word.length() >= 5)
				.count();
		System.out.println("Stream: " + streamCount);
	}
}
