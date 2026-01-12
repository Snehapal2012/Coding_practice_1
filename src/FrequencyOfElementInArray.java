import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfElementInArray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        Map<Integer, Long> map=ar.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        map.forEach((ele,freq)->System.out.println(ele+"="+freq));
    }
}
