package Day5;

import java.util.Scanner;

public class GridRowZeroCleaner {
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

        // Original 0 wale rows aur columns ko mark karne ke liye
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        // Pass 1: Sirf record karo kahan 0 hai
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (arr[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

        // Pass 2: Mark kiye hue rows aur columns ko 0 kar do
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    arr[i][j] = 0;
                }
            }
        }

        // Updated grid print karo
        for (int i = 0; i < rows; i++) {
            System.out.print("[");
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j]);
                if (j < cols - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}