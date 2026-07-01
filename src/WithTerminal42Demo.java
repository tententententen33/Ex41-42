import java.util.List;

public class WithTerminal42Demo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream", "Lambda");

		words.stream()
				.filter(word -> {
					System.out.println("filter 確認: " + word);
					return word.length() >= 5;
				})
				.forEach(word -> System.out.println("出力: " + word));
	}
}
