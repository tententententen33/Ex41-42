import java.util.stream.IntStream;

public class StreamDrop {
	public static void main(String[] args) {
		IntStream.of(-2, -5, 0, 3, -1, 2)
				.dropWhile(i -> i < 0)
				//tureが続くだけ消す
				.forEach(System.out::println);
	}
}
