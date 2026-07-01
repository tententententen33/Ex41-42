import java.util.stream.Stream;

public class StreamFindFirstNone42Demo {
	public static void main(String[] args) {
		var result = Stream.of("バラ", "あさがお", "うめ")
				.filter(s -> s.startsWith("さ"))
				.findFirst();

		System.out.println(result.orElse("見つかりません"));
	}
}
