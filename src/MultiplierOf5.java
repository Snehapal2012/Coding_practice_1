import java.util.Arrays;
import java.util.List;

public class MultiplierOf5 {
    public static void main(String[] args) {
        List<Integer> items= Arrays.asList(1,90,5,30,2);
        items.stream().filter(i->i%5==0).forEach(System.out::println);
    }
}
