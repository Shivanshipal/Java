import java.util.Scanner;

public class CurrencyConverter {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Currency Converter");
        System.out.println("1. USD to INR");
        System.out.println("2. EUR to USD");
        System.out.println("3. GBP to INR");
        System.out.println("4. JPY to USD");
        System.out.println("5. AUD to EUR");
        System.out.print("Choose an option (1-5): ");
        int choice = input.nextInt();

        System.out.print("Enter amount: ");
        double amount = input.nextDouble();

        double result = 0;

        if (choice == 1) {
            result = amount * 83.15; // USD to INR
            System.out.println("Result: ₹" + result);
        } else if (choice == 2) {
            result = amount * 1.07; // EUR to USD
            System.out.println("Result: $" + result);
        } else if (choice == 3) {
            result = amount * 104.30; // GBP to INR
            System.out.println("Result: ₹" + result);
        } else if (choice == 4) {
            result = amount * 0.0068; // JPY to USD
            System.out.println("Result: $" + result);
        } else if (choice == 5) {
            result = amount * 0.60; // AUD to EUR
            System.out.println("Result: €" + result);
        } else {
            System.out.println("Invalid option!");
        }
    }


    
}
