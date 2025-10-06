package com.pluralsight;
import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        System.out.println("Simple Calculator Program:");
        System.out.println("1. Mortgage Calculator");
        System.out.println("2. Future Value Calculator");
        System.out.println("3. Present Value Calculator");
        System.out.println("Enter your choice: ");
        choice = input.nextInt();

        if(choice == 1)
            mortgageCalculator(input);
        else if(choice ==2)
            futureValueCalculator(input);
        else
            presentValueCalculator(input);

    }

    public static void mortgageCalculator(Scanner input)
    {
        System.out.println("Mortgage Calculator:");
        System.out.print("Loan amount: ");
        double principal = input.nextDouble();
        System.out.print("Interest rate: ");
        double rate = input.nextDouble()/100;
        System.out.print("Years: ");
        int years = input.nextInt();

        int months = years *12;
        double monthlyRate = rate /12;

        double monthlyPayment = principal * (monthlyRate * Math.pow(1+monthlyRate, months)) / (Math.pow(1+monthlyRate, months)-1);

        double totalPaid = monthlyPayment*months;
        double totalInterest = totalPaid - principal;

        System.out.printf("Monthly Payment $%.2f\n", monthlyPayment);
        System.out.printf("Total Interest Paid $%.2f\n", totalInterest);
    }

    public static void futureValueCalculator(Scanner input)
    {
        System.out.println("Future Value Calculator:");
        System.out.print("Deposit amount: ");
        double principal = input.nextDouble();
        System.out.print("Annual rate: ");
        double rate = input.nextDouble()/100;
        System.out.print("Years: ");
        int years = input.nextInt();

        double futureValue = principal * Math.pow((1+(rate/365)), 365*years);

        double interest = futureValue - principal;

        System.out.printf("Future Value $%.2f\n", futureValue);
        System.out.printf("Interest earned $%.2f\n", interest);
    }

    public static void presentValueCalculator(Scanner input)
    {
        System.out.println("Present Value of Annuity:");
        System.out.print("Monthly payout: ");
        double payment = input.nextDouble();
        System.out.print("Annual rate: ");
        double rate = input.nextDouble()/100;
        System.out.print("Years: ");
        int years = input.nextInt();

        int months = years*12;
        double monthlyRate = rate/12;

        double presentValue = payment * (1 - Math.pow(1+monthlyRate, -months)) / monthlyRate;

        System.out.printf("Present Value Needed $%.2f\n", presentValue);
    }

}
