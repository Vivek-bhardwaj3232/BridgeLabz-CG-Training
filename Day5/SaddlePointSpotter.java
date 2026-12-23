package Day5;

import java.util.Scanner;

public class SaddlePointSpotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < rows; i++) {
            int minVal = arr[i][0];
            int minCol = 0;

            // Row ka smallest element aur uska column nikal lo
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < minVal) {
                    minVal = arr[i][j];
                    minCol = j;
                }
            }

            // Check karo kya ye apne column mein sabse bada hai
            boolean isMaxInCol = true;
            for (int r = 0; r < rows; r++) {
                if (arr[r][minCol] > minVal) {
                    isMaxInCol = false;
                    break;
                }
            }

            if (isMaxInCol) {
                System.out.println("Saddle Point: " + minVal + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found");
        }
    }
}