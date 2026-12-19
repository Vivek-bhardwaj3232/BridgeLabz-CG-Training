package Day2;

import java.util.Scanner;

public class QuadraticEqn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if(a == 0){
            System.out.println("Invalid input: Coefficient 'a' cannot be 0.");
            return;
        }
        
        double discriminant = (b*b) - (4*a*c);
        if(discriminant > 0){
            double root1 = (-b + Math.sqrt(discriminant))/(2*a);
            double root2 = (-b - Math.sqrt(discriminant))/(2*a);

            // Two decimal places ke liye Math.round use kiya h
            root1 = Math.round(root1*100.0)/100.0;
            root2 = Math.round(root2*100.0)/100.0;
            System.out.println("Discriminant: "+discriminant+" | Nature : Two Real Rots root1: " + root1+" | root2: "+root2);

        }else if(discriminant == 0){
            double root = -b/(2*a);
            root = Math.round(root * 100.0)/100.0;
            System.out.println("Discriminant: 0.0 | Nature: One Repeated Real Root root: "+root);
        }else{
            discriminant = Math.round(discriminant * 100.0)/100.0;
            System.out.println("Discriminant: "+discriminant+" | Nature: Complex (No Real Roots)");
        }
    }
}
