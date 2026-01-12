import java.util.stream.IntStream;

public class SumOfFirst10Numbers {
    public static void main(String[] args) {
        int s=IntStream.rangeClosed(1,10).sum();
        System.out.println(s);
    }
}
