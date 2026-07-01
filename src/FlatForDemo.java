import java.util.List;

public class FlatForDemo {
	public static void main(String[] args) {
		var list = List.of(
				List.of("あいう", "かきく", "さしす"),
				List.of("たちつ", "なにぬ"),
				List.of("はひふ", "まみむ"));

		for (var sublist : list) {
			for (var str : sublist) {
				System.out.println(str);
			}
		}
	}
}