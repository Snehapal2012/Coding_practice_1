import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateElements {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,29,10,76,67,45,67,80);
        List<Integer> result=list.stream().distinct().collect(Collectors.toList());
        System.out.println(result);
    }
}
