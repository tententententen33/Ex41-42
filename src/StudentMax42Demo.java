import java.util.Comparator;
import java.util.List;

class Student42 {
	private String name;
	private int score;

	public Student42(String name, int score) {
		this.name = name;
		this.score = score;
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	@Override
	public String toString() {
		return name + ":" + score;
	}
}

public class StudentMax42Demo {
	public static void main(String[] args) {
		List<Student42> students = List.of(
				new Student42("Sato", 70),
				new Student42("Tanaka", 92),
				new Student42("Suzuki", 58));

		var top = students.stream()
				.max(Comparator.comparingInt(Student42::getScore));

		System.out.println(top.orElse(new Student42("なし", 0)));
	}
}
