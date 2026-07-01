import java.util.List;

public class MapToIntSum42Demo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream", "Lambda");

		int totalLength = words.stream()
				.mapToInt(word -> word.length())
				.sum();

		double averageLength = words.stream()
				.mapToInt(String::length)
				.average()
				.orElse(0.0);

		System.out.println("文字数合計: " + totalLength);
		System.out.println("平均文字数: " + averageLength);
	}
}