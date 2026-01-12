import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseOrder {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,98,28,37,65,50,34);
        list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}
