import java.util.stream.Stream;

public class StreamCount42Demo {
	public static void main(String[] args) {
		long count = Stream.of("バラ", "あさがお", "チューリップ", "さくら")
				.filter(s -> s.length() > 3)
				.count();

		System.out.println("4 文字より長い花の数: " + count);
	}
}
