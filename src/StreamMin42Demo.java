import java.util.Comparator;
import java.util.stream.Stream;

public class StreamMin42Demo {
	public static void main(String[] args) {
		var result = Stream.of("めばる", "さんま", "ひらめ", "いわし", "ほっけ")
				.min(Comparator.naturalOrder());

		System.out.println(result.orElse("なし"));
	}
}
