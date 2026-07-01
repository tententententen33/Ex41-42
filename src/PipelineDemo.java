import java.util.List;
public class PipelineDemo {
	public static void main(String[] args) {
		List<String> words = List.of(
			"java", "stream", "java", "api", "lambda", "map", "filter"	
		);
		
		words.stream()
			.peek(word -> System.out.println("入力: " + word))
			.distinct()
			.filter(word -> word.length() >= 4)
			.map(String :: toUpperCase)
			.sorted()
			.forEach(word -> System.out.println("出力: " + word));
	}
}
