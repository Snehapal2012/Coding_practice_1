import java.util.Scanner;

public class MaxCountOfPveOrNve {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scan.nextInt();
        }
        MaxCountOfPveOrNve l=new MaxCountOfPveOrNve();
        System.out.println(l.maxCount(arr));
    }
    public int maxCount(int[] nums){
       int pos=findFirstPve(nums);
       int neg=findLastNve(nums);
       int posCount=nums.length-pos;
       int negCount=neg+1;
       return Math.max(posCount,negCount);
    }
    public int findFirstPve(int[] nums){
        int l=0,r= nums.length-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if(nums[m]>0){
                r=m-1;
            }else {
                l=m+1;
            }
        }
        return l;
    }
    public int findLastNve(int[] nums){
        int l=0,r= nums.length-1;
        while (l<=r){
            int m=l+(r-l)/2;
            if(nums[m]<0){
                l=m+1;
            }
            else{
                r=m-1;
            }
        }
        return r;
    }
}
