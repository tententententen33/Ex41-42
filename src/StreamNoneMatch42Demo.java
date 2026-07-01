import java.util.stream.IntStream;

public class StreamNoneMatch42Demo {
	public static void main(String[] args) {
		boolean noZero = IntStream.of(1, 10, 5, -5, 12)
				.noneMatch(v -> v == 0);

		System.out.println("0 がないか: " + noZero);
	}
}
