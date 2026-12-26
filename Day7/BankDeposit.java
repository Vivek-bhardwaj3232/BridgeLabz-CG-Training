package Day7;

import java.util.Scanner;

public class BankDeposit{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();

        int total = 0;

        for(int i=0; i<n; i++){
            System.out.print("Enter deposit amount: ");
            int amount = sc.nextInt();

            if(amount==0){
                System.out.println("Skipped canceled slip");
                continue;
            }

            if(amount==99999){
                System.out.println("Emergency freeze triggered!");
                break;
            }

            System.out.println("Counted slip: Rs " + amount);
            total += amount;
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}