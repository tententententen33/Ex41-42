import java.util.List;

public class MapMultiConditionDemo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream", "Go", "Lambda");

		words.stream()
				.<String> mapMulti((word, out) -> {
					if (word.length() >= 4) {
						out.accept(word);
						out.accept(word.toUpperCase());
					}
				})
				.forEach(System.out::println);
	}
}
