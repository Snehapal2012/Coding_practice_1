import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FrequencyoftheMostFrequentElement {

    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left=0, sum=0,maxFreq=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            if((long)nums[right]*(right-left+1)-sum>k){
               // sum+=nums[right-left+1];
                sum-=nums[left++];

            }
            maxFreq=Math.max(maxFreq,right-left+1);
        }
        return maxFreq;
    }
    public static void main(String[] args) {
        FrequencyoftheMostFrequentElement sol = new FrequencyoftheMostFrequentElement();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        int k= scan.nextInt();

        int res = sol.maxFrequency(nums, k);
        System.out.println(res); // Output: [1, 2, 3, 4]
    }
}
