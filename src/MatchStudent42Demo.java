import java.util.List;

public class MatchStudent42Demo {
	public static void main(String[] args) {
		List<Integer> scores = List.of(45, 58, 70, 92, 100);
		
		boolean hasPerfect = scores.stream()
				.anyMatch(score -> score == 100);
		
		boolean allPass = scores.stream()
				.allMatch(score -> score >= 60);
		
		boolean noNegative = scores.stream()
				.noneMatch(score -> score < 0);
		
		System.out.println("100点がいるか: " + hasPerfect);
		System.out.println("全員60点以上か: " + allPass);
		System.out.println("負の点数がいないか: " + noNegative);
	}
}
