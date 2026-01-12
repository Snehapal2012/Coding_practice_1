import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import static java.lang.Math.max;


public class LongestConsecutiveSubsequence {
    public static void main(String[] args) {
     Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scan.nextInt();
        }
        LongestConsecutiveSubsequence l=new LongestConsecutiveSubsequence();
        System.out.println(l.longest(arr));
    }
    public int longest(int[] arr) {
        if(arr.length==0) return 0;
        int l=1;
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(Integer i:set){
            if(!set.contains(i-1)){
                int c=1;
                int x=i;
                while(set.contains(x+1)){
                    x=x+1;
                    c=c+1;
                }
                l=Math.max(l,c);
            }
        }
        return l;
    }
}
