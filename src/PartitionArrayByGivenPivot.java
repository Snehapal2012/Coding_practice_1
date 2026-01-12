import java.util.Scanner;

public class PartitionArrayByGivenPivot {
    public int[] pivotArray(int[] nums, int pivot) {
        int l=0,r=nums.length-1;
        int m=(nums.length-1)/2;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==pivot){
                int t=nums[i];
                nums[i]=nums[m];
                nums[m]=t;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot && i>m){
                int t=nums[m-1];
                nums[m-1]=nums[i];
                nums[i]=t;
            }else if(nums[i]>pivot && i<m){
                int t=nums[m+1];
                nums[m+1]=nums[i];
                nums[i]=t;
            }else if(nums[i]==pivot && i!=m){
                int t=nums[m+1];
                nums[m+1]=nums[i];
                nums[i]=t;
            }
        }
        return nums;
    }
    public static void main(String[] args) {
        PartitionArrayByGivenPivot sol = new PartitionArrayByGivenPivot();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        int k= scan.nextInt();

        sol.pivotArray(nums,k); // Output: [1, 2, 3, 4]
    }
}
