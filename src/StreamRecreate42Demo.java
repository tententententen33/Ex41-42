import java.util.List;

public class StreamRecreate42Demo {
	public static void main(String[] args) {
		List<String> words = List.of("Java", "API", "Stream");

		long count = words.stream().count();
		System.out.println("件数: " + count);

		words.stream()
				.forEach(System.out::println);
	}
}