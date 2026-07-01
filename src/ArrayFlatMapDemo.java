import java.util.Arrays;
import java.util.List;

public class ArrayFlatMapDemo {
	public static void main(String[] args) {
		List<int[]> data = List.of(
				new int[] {1, 2, 3},
				new int[] {4, 5},
				new int[] {6, 7, 8}
		);
		
		data.stream()
			.flatMapToInt(array -> Arrays.stream(array))
			.forEach(System.out :: println);
	}
}
