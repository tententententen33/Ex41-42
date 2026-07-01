import java.util.stream.Stream;

public class StreamForEachOrdered42Demo {
	public static void main(String[] args) {
		Stream.of("バラ", "あさがお", "チューリップ", "さくら")
				.parallel()
				.forEachOrdered(System.out::println);
	}
}