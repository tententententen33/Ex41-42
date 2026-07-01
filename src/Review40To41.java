import java.util.Comparator;
import java.util.List;

public class Review40To41 {
	public static void main(String[] args) {
		List<Integer> scores = List.of(45, 58, 70, 92, 100, 83, 76);
		
		scores.stream()
			.filter(score -> score >= 60)
			.sorted(Comparator.reverseOrder())
			.limit(3)
			.forEach(score -> System.out.println(score + "点"));
	}
}
