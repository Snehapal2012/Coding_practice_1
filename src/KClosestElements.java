import java.util.*;

public class KClosestElements {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - k;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // Compare distances between x and the window edges
            if (x - arr[mid] > arr[mid + k] - x) {
                // Move window to the right
                left = mid + 1;
            } else {
                // Move window to the left
                right = mid;
            }
        }

        // Create and return the result sublist
        List<Integer> result = new ArrayList<>();
        for (int i = left; i < left + k; i++) {
            result.add(arr[i]);
        }
        return result;
    }

    // Example usage
    public static void main(String[] args) {
        KClosestElements sol = new KClosestElements();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scan.nextInt();
        }
        int k= scan.nextInt();
        int x= scan.nextInt();
        List<Integer> res = sol.findClosestElements(arr, k, x);
        System.out.println(res); // Output: [1, 2, 3, 4]
    }
}