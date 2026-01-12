import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepeatedElement {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,29,50,10,30,10,29);
        Map<Integer, Long> countOfElement=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map.Entry<Integer,Long> element=countOfElement.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println("Element: "+element.getKey());
        System.out.println("Count: "+element.getValue());

        List<String> list1=Arrays.asList("Pen","Book","Pen","Book","Pen","Ice cream","Jalebi","halua");
        Map<String,Long> count=list1.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map.Entry<String,Long> e=count.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println("Element: "+e.getKey());
        System.out.println("Count: "+e.getValue());
    }
}
