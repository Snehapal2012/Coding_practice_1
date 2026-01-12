import java.util.Arrays;
import java.util.List;

public class CommonElementsOf2Arrays {
    public static void main(String[] args) {
        List<Integer> items= Arrays.asList(1,9,5,3,2);
        List<Integer> item=Arrays.asList(9,3,5,8,6);
        items.stream().filter(item::contains).forEach(System.out::println);
    }
}
