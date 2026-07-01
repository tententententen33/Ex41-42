import java.util.stream.IntStream;

public class StreamMatch42Demo {
	public static void main(String[] args) {
		boolean allPositive = IntStream.of(1, 10, 5, -5, 12)
				.allMatch(v -> v >= 0);

		System.out.println("すべて 0 以上か: " + allPositive);
	}
}
