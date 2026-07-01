import java.util.stream.Stream;

class Person41A {
	String name;
	int age;

	Person41A(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name + "（" + age + "歳）";
	}
}

public class PersonDistinctSimpleDemo {
	public static void main(String[] args) {
		Stream.of(
				new Person41A("山田", 40),
				new Person41A("高野", 30),
				new Person41A("山田", 45))
				.distinct()
				.forEach(System.out::println);
	}
}