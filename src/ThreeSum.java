import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        int sum=0;
        HashMap<Integer,Integer> map=new HashMap<>();

        List<List<Integer>> list=new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<nums.length-1;i++){
            int j=i+1;
            sum+=nums[i]+nums[j];
            if(map.containsKey(0-sum)){
                int k=map.get(0-sum);
                if(i!=j && i!=k && j!=k){
                    l.add(nums[i]);
                    l.add(nums[j]);
                    l.add(nums[k]);
                    list.add(l);
                }
            }
        }
        return list;
    }
    public static void main(String[] args) {
        ThreeSum sol = new ThreeSum();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        //int k= scan.nextInt();

        sol.threeSum(nums); // Output: [1, 2, 3, 4]
    }
}
