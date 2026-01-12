import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MinMax {
    public static void main(String[] args) {
        List<Integer> items= Arrays.asList(1,9,5,3,2);
        Integer i=items.stream().max(Comparator.naturalOrder()).get();
        System.out.println(i);
        Integer j=items.stream().min(Comparator.naturalOrder()).get();
        System.out.println(j);
    }
}
