import java.util.stream.IntStream;

public class StreamAnyMatch42Demo {
	public static void main(String[] args) {
		boolean hasNegative = IntStream.of(1, 10, 5, -5, 12)
				.anyMatch(v -> v < 0);

		System.out.println("負の数があるか: " + hasNegative);
	}
}
