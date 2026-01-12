import java.util.Scanner;

public class MoveZeros {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        MoveZeros moveZeros=new MoveZeros();
        moveZeros.move(nums);
    }
    public void move(int[] nums){
     for(int i=0;i< nums.length-1;i++){
         for(int j=i+1;j< nums.length;j++){
             if(nums[i]==0){
                 int t=nums[i];
                 nums[i]=nums[j];
                 nums[j]=t;
             }
         }
     }
     for(int i=0;i< nums.length;i++){
         System.out.print(nums[i]+" ");
     }
    }
}
