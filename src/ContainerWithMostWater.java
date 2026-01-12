import java.util.Scanner;

public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int h=0,sh=0,c=0;
        for(int i=0;i<height.length;i++){
            if(h<height[i]){
                sh=h;
                h=height[i];
            }
            if(h==height[i]){
                c++;
            }
            else if(h>height[i] && sh<height[i]){
                sh=height[i];
            }
        }
        if(sh==0){return height[0];}
        if(c>0){ return h*h;}
        return sh*sh;
    }
    public static void main(String[] args) {
        ContainerWithMostWater sol = new ContainerWithMostWater();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]= scan.nextInt();
        }
        //int k= scan.nextInt();

        sol.maxArea(nums); // Output: [1, 2, 3, 4]
    }
}
