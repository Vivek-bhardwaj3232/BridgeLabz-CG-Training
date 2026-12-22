package Day4;

import java.util.*;

public class ExactChangeCoin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int change = paid - fare;

        System.out.println("Change: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.println(notes[i] + " x " + count);
            }

            change = change % notes[i];
        }
    }   
}
