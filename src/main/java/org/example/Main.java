package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Financial Calculators ===");
            System.out.println("1) Mortgage (monthly payment + total interest)");
            System.out.println("2) CD Future Value (daily compounding) + total interest");
            System.out.println("3) Present Value of an Annuity");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runMortgageCalculator(scanner);
                    break;
                case "2":
                    runCdFutureValueCalculator(scanner);
                    break;
                case "3":
                    runAnnuityPresentValueCalculator(scanner);
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static double readDouble(java.util.Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void runMortgageCalculator(java.util.Scanner scanner) {
        System.out.println("\n--- Mortgage Calculator ---");
        double principal = readDouble(scanner, "Loan principal ($): ");
        double annualRatePercent = readDouble(scanner, "Annual interest rate (%): ");
        int years = (int) readDouble(scanner, "Loan term (years): ");

        double r = annualRatePercent / 100.0;
        double i = r / 12.0;
        int n = years * 12;

        double monthlyPayment;
        if (i == 0) {
            monthlyPayment = principal / n;
        } else {
            double factor = Math.pow(1 + i, n);
            monthlyPayment = principal * (i * factor) / (factor - 1);
        }

        double totalInterest = (monthlyPayment * n) - principal;

        System.out.printf("Monthly payment: $%.2f%n", monthlyPayment);
        System.out.printf("Total interest:  $%.2f%n", totalInterest);
    }

    private static void runCdFutureValueCalculator(java.util.Scanner scanner) {
        System.out.println("\n--- CD Future Value (Daily Compounding) ---");
        double principal = readDouble(scanner, "Deposit ($): ");
        double annualRatePercent = readDouble(scanner, "Annual interest rate (%): ");
        double years = readDouble(scanner, "Years: ");

        double r = annualRatePercent / 100.0;
        int daysPerYear = 365;
        double fv = principal * Math.pow(1 + (r / daysPerYear), daysPerYear * years);
        double interest = fv - principal;

        System.out.printf("Future value:   $%.2f%n", fv);
        System.out.printf("Total interest: $%.2f%n", interest);
    }

    private static void runAnnuityPresentValueCalculator(java.util.Scanner scanner) {
        System.out.println("\n--- Present Value of an Annuity (Ordinary) ---");
        double monthlyPayout = readDouble(scanner, "Monthly payout ($): ");
        double annualRatePercent = readDouble(scanner, "Expected annual interest rate (%): ");
        int years = (int) readDouble(scanner, "Years to pay out: ");

        double r = annualRatePercent / 100.0;
        double i = r / 12.0;
        int n = years * 12;

        double pv;
        if (i == 0) {
            pv = monthlyPayout * n;
        } else {
            pv = monthlyPayout * (1 - Math.pow(1 + i, -n)) / i;
        }

        System.out.printf("Present value needed today: $%.2f%n", pv);
    }
}

