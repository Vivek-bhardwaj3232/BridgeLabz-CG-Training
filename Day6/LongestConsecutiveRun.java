package Day6;

import java.util.*;

public class LongestConsecutiveRun {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of badges: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter badge numbers: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int count = 1;
        int maxCount = 1;

        for(int i = 1; i < n; i++){

            if(arr[i] == arr[i - 1]){
                continue;
            }

            if((long) arr[i] - arr[i - 1] == 1){
                count++;
            }else {
                count = 1;
            }

            if(count > maxCount){
                maxCount = count;
            }
        }

        if(n == 0){
            maxCount = 0;
        }

        System.out.println("Longest Consecutive Run Length: " + maxCount);
    }
}