import java.util.stream.Stream;

public class StreamForEachParallel42Demo {
	public static void main(String[] args) {
		Stream.of("バラ", "あさがお", "チューリップ", "さくら")
				.parallel()
				.forEach(v -> System.out.println(v));
	}
}