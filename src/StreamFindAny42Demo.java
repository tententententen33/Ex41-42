import java.util.stream.Stream;

public class StreamFindAny42Demo {
	public static void main(String[] args) {
		var result = Stream.of("バラ", "あさがお", "さざんか", "うめ", "さくら", "もも")
				.parallel()
				.filter(s -> s.startsWith("さ"))
				.findAny();

		System.out.println(result.orElse("見つかりません"));
	}
}
