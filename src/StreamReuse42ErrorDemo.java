import java.util.List;
import java.util.stream.Stream;

public class StreamReuse42ErrorDemo {
	public static void main(String[] args) {
		Stream<String> stream = List.of("Java", "API", "Stream").stream();

		long count = stream.count();
		System.out.println("件数: " + count);

		// 同じ Stream をもう一度使うことはできません。 
		// 次の行のコメントを外すと、実行時エラーになります。 
		// stream.forEach(System.out::println); 
	}
}