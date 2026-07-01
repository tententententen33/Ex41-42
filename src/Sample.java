import java.util.List;

public class Sample {
	public static void main(String[] args) {

		var data = List.of(
				List.of("A", "B"),
				List.of("C", "D"));

		data.stream()
				.map(list -> list.stream())
				.forEach(System.out::println);
	}
}
