package Day2;

import java.util.Scanner;

public class LoanApproval {
    public static String screenLoan(int creditScore, double annualIncome, double debtRatio){
        if(creditScore < 600){
            return "Rejected";
        }

        if(creditScore >= 750 && debtRatio <= 40.0){
            return "Approved (Prime 9.0%)";
        }

        if(creditScore >= 600 && creditScore <=749 && debtRatio <= 35.0 && annualIncome >= 400000.0){
            return "Approved (Standard 11.5%)";
        }

        return "Manual Review";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int creditScore = sc.nextInt();
        double annualIncome = sc.nextDouble();
        double debtRatio = sc.nextDouble();

        String decision = screenLoan(creditScore, annualIncome, debtRatio);
        System.out.println("Loan Decision: "+decision);
    }
}
