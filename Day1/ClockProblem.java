package Day1;

import java.util.Scanner;

public class ClockProblem {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Time: ");
        String time = sc.nextLine();

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0].trim());
        int minute = Integer.parseInt(parts[1].trim());


        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;


        double angle = Math.abs(hourAngle - minuteAngle);


        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf(
                "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                hour, minute, angle
        );
    }   
}
