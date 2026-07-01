import java.util.HashSet;
import java.util.stream.Stream;

class Person41B {
	String name;
	int age;

	Person41B(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name + "（" + age + "歳）";
	}
}

public class StreamDistinctObj {
	public static void main(String[] args) {
		var set = new HashSet<String>();

		Stream.of(
				new Person41B("山田", 40),
				new Person41B("高野", 30),
				new Person41B("大川", 35),
				new Person41B("山田", 45))
				.filter(p -> set.add(p.name))
				.forEach(System.out::println);
	}
}
