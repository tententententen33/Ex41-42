import java.util.stream.Stream;

public class PeekMapDemo {
	public static void main(String[] args) {
		Stream.of("java", "stream", "api")
				.peek(s -> System.out.println("変換前: " + s))
				.map(String::toUpperCase)
				.peek(s -> System.out.println("変換後: " + s))
				.forEach(s -> System.out.println("出力: " + s));
	}
}
