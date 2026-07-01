import java.util.List;

public class NoTerminal42Demo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream", "Lambda");

		words.stream()
				.filter(word -> {
					System.out.println("filter 確認: " + word);
					return word.length() >= 5;
				});

		System.out.println("終端処理がないため、filter の中は実行されません");
	}
}