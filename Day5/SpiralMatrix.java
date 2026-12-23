package Day5;

import java.util.*;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                arr[r][c] = sc.nextInt();
            }
        }

        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;
        List<Integer> visited = new ArrayList<>();

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) visited.add(arr[top][c]);
            top++;

            for (int r = top; r <= bottom; r++) visited.add(arr[r][right]);
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) visited.add(arr[bottom][c]);
                bottom--;
            }

            if (left <= right) {
                for (int r = bottom; r >= top; r--) visited.add(arr[r][left]);
                left++;
            }
        }

        System.out.println("Spiral Order: " + visited);
    }
}
