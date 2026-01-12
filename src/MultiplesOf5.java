import java.util.Arrays;
import java.util.List;

public class MultiplesOf5 {
    public static void main(String[] args) {
        List<Integer> items= Arrays.asList(1,9,5,3,2);
        items.stream().mapToInt(i->i*5).forEach(System.out::println);
    }
}
