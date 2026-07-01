import java.util.Comparator;
import java.util.stream.Stream;

public class StreamMax42Demo {
	public static void main(String[] args) {
		var result = Stream.of(70, 45, 100, 58, 92)
				.max(Comparator.naturalOrder());

		System.out.println("最高点: " + result.orElse(0));
	}
}
