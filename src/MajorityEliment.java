import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class MajorityEliment {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> l=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            int count=map.getOrDefault(num,0)+1;
            map.put(num,count);
            if(count>nums.length/3){
                l.add(num);
            }
        }
        return l;
    }
    public static void main(String[] args) {
        MajorityEliment sol = new MajorityEliment();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        //int k= scan.nextInt();

        sol.majorityElement(nums); // Output: [1, 2, 3, 4]
    }
}
