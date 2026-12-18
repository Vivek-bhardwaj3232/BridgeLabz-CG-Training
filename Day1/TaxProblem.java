package Day1;

import java.util.Scanner;

public class TaxProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double base = 0;

        if (income <= 300000) {
            base = 0;
        }
        else if (income <= 700000) {
            base = (income - 300000) * 0.05;
        }
        else if (income <= 1200000) {
            base = 20000 + (income - 700000) * 0.10;
        }
        else {
            base = 70000 + (income - 1200000) * 0.15;
        }

        double cess = base * 0.04;
        double total = base + cess;
        double net = income - total;

        System.out.println(base);
        System.out.println(cess);
        System.out.println(total);
        System.out.println(net);
    }
}
