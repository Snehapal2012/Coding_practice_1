import java.sql.Array;
import java.sql.Connection;
import java.util.*;

public class FindUnion {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]= scan.nextInt();
        }
        int m= scan.nextInt();
        int[] b=new int[n];
        for(int i=0;i<m;i++){
            b[i]= scan.nextInt();
        }

        System.out.println(find(a,b));
    }
    public static ArrayList<Integer> find(int[] a,int[] b){
        ArrayList<Integer> list=new ArrayList<>();
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<a.length;i++){
            set.add(a[i]);
        }
        for(int i=0;i<b.length;i++){
            set.add(b[i]);
        }
        for(Integer i:set){
            list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}
