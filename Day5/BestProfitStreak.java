package Day5;

import java.util.Scanner;

public class BestProfitStreak{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {
            // Ya to purani streak aage badhao ya aaj ke din se nayi streak shuru karo
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Ab tak ka sabse bada total update karo
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}