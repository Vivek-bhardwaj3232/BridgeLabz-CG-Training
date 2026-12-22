package Day4;

import java.util.*;

public class TrainArrival {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration (minutes): ");
        int duration = sc.nextInt();

        // Convert departure time to minutes and add duration
        int totalMinutes = (hour * 60) + minute + duration;

        // Calculate number of days
        int days = totalMinutes / 1440;

        // Calculate remaining minutes
        int remainingMinutes = totalMinutes % 1440;

        // Convert remaining minutes into hours and minutes
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        // Display arrival time
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",arrivalHour, arrivalMinute, days);
    }
}
