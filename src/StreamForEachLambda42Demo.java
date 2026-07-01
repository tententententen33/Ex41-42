import java.util.stream.Stream;

public class StreamForEachLambda42Demo {
	public static void main(String[] args) {
		Stream.of("バラ", "あさがお", "チューリップ", "さくら")
				.forEach(v -> System.out.println("花: " + v));
	}
}
