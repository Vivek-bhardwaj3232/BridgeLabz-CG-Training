package Day2;

import java.util.Scanner;

public class HotelBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = Character.toUpperCase(sc.next().charAt(0));
        int n = sc.nextInt();
        boolean peak = sc.next().equalsIgnoreCase("Yes");
        boolean wknd = sc.next().equalsIgnoreCase("Yes");
        boolean bf = sc.next().equalsIgnoreCase("Yes");

        double base = 0;
        if (room == 'S') base = 2500;
        else if (room == 'D') base = 4000;
        else if (room == 'U') base = 7000;
        else {
            System.out.println("Invalid room type!");
            return;
        }

        double rate = base;
        if (peak) rate += base * 0.25;
        if (wknd) rate += 500;
        if (bf) rate += 350;

        double total = rate * n;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", n, total);
    }
}