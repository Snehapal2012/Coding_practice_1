import javax.swing.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class OddEvenNumber {
    public static void main(String[] args)
    {
        List<Integer> list= Arrays.asList(71,18,42,21,67,95,14,87,56);

    Map<Boolean,List<Integer>> oddEvenMap=list.stream().collect(Collectors.partitioningBy(i->i%2==0));

    Set<Map.Entry<Boolean,List<Integer>>> entrySet=oddEvenMap.entrySet();

    for(Map.Entry<Boolean,List<Integer>> entry:entrySet){
        System.out.println("---------------------");
        if(entry.getKey())
        {
            System.out.println("Even Numbers:");
        }
        else {
            System.out.println("Odd Numbers:");
        }
        System.out.println("----------------------------");
        List<Integer> list1=entry.getValue();
        for(int i:list1){
            System.out.println(i);
        }
    }
    }
}
