import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseOfEachWordOfAString {
    public static void main(String[] args) {
        String s="Today is Thursday";
        String reverse=Arrays.stream(s.split(" ")).map(r->new StringBuffer(r).reverse()).collect(Collectors.joining(" "));
        System.out.println(reverse);
    }
}
