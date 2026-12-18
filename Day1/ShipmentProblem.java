package Day1;

import java.util.Scanner;

public class ShipmentProblem {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        String ch=sc.next();

        double cost=0;
        switch (ch){
            case "N":
                cost=12;
                break;
            case "S":
                cost=15;
                break;
            case "E":
                cost=18;
                break;
            case "W":
                cost=14;
                break;
            default:
                break;
        }

        int weight= sc.nextInt();
        double baseprice=cost*weight;
        double heavyfee=0;
        if(weight>50){
            heavyfee=baseprice*0.1;
        }

        String hazard=sc.next();
        int hazardfee=0;
        if(hazard.equals("Yes")){
            hazardfee=500;
        }

        String priority=sc.next();
        double pfee=0;
        if(priority.equals("Yes")){
            pfee=(baseprice+heavyfee+hazardfee)*1.25;
        }

        System.out.println(baseprice);
        System.out.println(heavyfee);
        System.out.println(hazardfee);
        System.out.println(pfee);
    }
}
