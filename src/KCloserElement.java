import java.util.List;
import java.util.Scanner;

public class KCloserElement {
    public int[] printKClosest(int[] arr, int k, int x) {
        // code here
        int l=0,r=arr.length-k;
        while(l<r){
            int mid=l+(r-l)/2;
            if((x-arr[mid])>(arr[mid+k]-x)){
                l=mid;
            }
            else{
                r=mid;
            }
        }
        int[] ans=new int[k];
        int j=0;
        for(int i=l;i<l+k;i++){
            ans[j++]=arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        KCloserElement sol = new KCloserElement();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scan.nextInt();
        }
        int k= scan.nextInt();
        int x= scan.nextInt();
        int[] res = sol.printKClosest(arr, k, x);
        System.out.println(res); // Output: [1, 2, 3, 4]
    }

}
