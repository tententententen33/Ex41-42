import java.util.stream.Stream;

public class StreamForEach42Demo {
	public static void main(String[] args) {
		Stream.of("バラ", "あさがお", "チューリップ", "さくら")
				.forEach(System.out::println);
	}
}
