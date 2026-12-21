package Day3;

import java.util.Scanner;

public class WaterSupplyMeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Water Usage (kL): ");
        double usage = sc.nextDouble();

        double waterCharge = 0;
        double extraCharge = 0;
        double discount = 0;

        if (usage < 0) {
            System.out.println("Invalid Usage");
            return;
        }

        // Calculate water charge
        if (usage <= 20) {
            waterCharge = usage * 15;
        }
        else if (usage <= 50) {
            waterCharge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            waterCharge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        // Calculate discount or extra charge
        if (usage < 15) {
            discount = 100;
        }
        else if (usage > 60) {
            extraCharge = waterCharge * 0.12;
        }

        // Calculate final bill
        double totalBill = waterCharge + extraCharge - discount;

        System.out.printf("Usage Charge: Rs %.2f | Extra Charge (12%%): Rs %.2f | Total: Rs %.2f%n", waterCharge, extraCharge, totalBill);
    }
}
