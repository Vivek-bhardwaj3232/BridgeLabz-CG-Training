package Day3;

import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        String mode = "";
        String seasonName = "";

        if (season == 'S') {
            seasonName = "Summer";

            if (temp > 28) {
                mode = "High Cool";
            } 
            else if (temp >= 23) {
                mode = "Eco Cool";
            } 
            else {
                mode = "Fan Only";
            }

        } 
        else if (season == 'W') {
            seasonName = "Winter";

            if (temp < 16) {
                mode = "High Heat";
            } 
            else if (temp <= 22) {
                mode = "Eco Heat";
            } 
            else {
                mode = "Fan Only";
            }
        } 
        else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);
    }
}
