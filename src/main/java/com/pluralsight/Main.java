package com.pluralsight;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice = 0;

        // Menu
        System.out.println("Simple Calculator Program:");
        System.out.println("1. Mortgage Calculator");
        System.out.println("2. Future Value Calculator");
        System.out.println("3. Present Value of Annuity Calculator");
        System.out.println("Enter which one you want (1-3): ");
        choice = input.nextInt();

        if (choice == 1) {
            mortgageCalculator(input);
        } else if (choice == 2) {
            futureValueCalculator(input);
        } else if (choice == 3) {
            presentValueCalculator(input);
        } else {
            System.out.println("Invalid choice. Please pick 1, 2, or 3.");
        }

    }

    public static void mortgageCalculator(Scanner input) {
        System.out.println("\nMortgage Calculator:");

        //user inputs
        System.out.print("Enter loan amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double rate = input.nextDouble() / 100; // turn % into decimal

        System.out.print("Enter loan term in years: ");
        int years = input.nextInt();

        int months = years * 12;
        double monthlyRate = rate / 12;

        // Here is the formular M = P * (i * (1 + i)^n) / ((1 + i)^n - 1)
        double monthlyPayment = principal * (monthlyRate * Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);

        double totalPaid = monthlyPayment * months;
        double totalInterest = totalPaid - principal;

        System.out.printf("Monthly Payment: $%.2f\n", monthlyPayment);
        System.out.printf("Total Interest Paid: $%.2f\n", totalInterest);
    }

    public static void futureValueCalculator(Scanner input) {
        System.out.println("\n Future Value Calculator:");

        //user inputs
        System.out.print("Enter deposit amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter your annual interest rate: ");
        double rate = input.nextDouble() / 100;

        System.out.print("Enter number of years: ");
        int years = input.nextInt();

        // Here is the formular FV = P * (1 + (r / 365))^(365 * t)
        double futureValue = principal * Math.pow((1 + (rate / 365)), (365 * years));

        double totalInterest = futureValue - principal;

        System.out.printf("Future Value: $%.2f\n", futureValue);
        System.out.printf("Total Interest Earned: $%.2f\n", totalInterest);
    }

    public static void presentValueCalculator(Scanner input) {
        System.out.println("\nPresent Value of Annuity Calculator");

        //User inputs
        System.out.print("Enter monthly payout amount: ");
        double payment = input.nextDouble();

        System.out.print("Enter annual interest rate (example: 2.5 for 2.5%): ");
        double rate = input.nextDouble() / 100;

        System.out.print("Enter number of years to pay out: ");
        int years = input.nextInt();

        int months = years * 12;
        double monthlyRate = rate / 12;

        // Here is the formula, PV = Pmt × (1 - (1 + i)^-n) / i
        double presentValue = payment * (1 - Math.pow(1 + monthlyRate, -months)) / monthlyRate;

        System.out.printf("Present Value Needed: $%.2f\n", presentValue);
    }
}