import java.util.Arrays;
import java.util.List;

public class SumOf2 {
    public static void main(String[] args) {
        List<Integer> items= Arrays.asList(1,9,5,3,2);
/**✅ Why is 0 used?

 Because you are performing addition.
 When reducing a stream with addition, the identity value must be:

 a value that does not change the result

 the starting point of the reduction

 the value returned if the stream is empty

 For addition, that value is 0:

 0 + x = x
 **/
/**
 * Operation	Identity
 * Sum	            0
 * Multiplication	1
 * String concat	""
 * Min	            +∞
 * Max	            -∞
 */


        Integer sum=items.stream().reduce(0,(a,b)->a+b);

        System.out.println("Reduce method: "+sum);

        Integer sum2=items.stream().mapToInt(Integer::intValue).sum();

        System.out.println("Map to Int method: "+sum2);

        Integer sum3=items.stream().filter(i->i>0).mapToInt(i->i).sum();

        System.out.println("Filter method: "+sum3);
    }
}
