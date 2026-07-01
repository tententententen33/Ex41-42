import java.util.stream.IntStream;

public class StreamSumAverage42Demo {
	public static void main(String[] args) {
		int[] scores = { 5, 1, 10, -3 };

		int total = IntStream.of(scores).sum();
		double average = IntStream.of(scores).average().orElse(0.0);

		System.out.println("合計: " + total);
		System.out.println("平均: " + average);
	}
}
