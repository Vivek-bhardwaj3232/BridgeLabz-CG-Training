package Day7;

import java.util.*;

public class Primefactor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int num = n;
        ArrayList<Integer> factors = new ArrayList<>();

        for(int i=2; i<=n/i; i++){
            while(n%i == 0){
                factors.add(i);
                n = n/i;
            }
        }

        if(n > 1){
            factors.add(n);
        }

        System.out.println("Prime Factors of " + num + ": " + factors);
    }
}