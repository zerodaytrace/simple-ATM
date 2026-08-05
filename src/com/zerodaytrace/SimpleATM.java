package com.zerodaytrace;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SimpleATM {
    // HashMap for O(1) PIN lookup and secure account mapping
    private static final Map<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
    // Inserting key-values pairs in a map
        accounts.put("4444", new Account("4444", new BigDecimal("1000.00")));
        accounts.put("2424", new Account("2424", new BigDecimal("5000.00")));

        // Create Scanner object
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Welcome to the Simple Java ATM");

        while (isRunning) {
            System.out.println("\nEnter your PIN (or 'exit' to quit): ");
            String inputLine = nextLineOrNull(scanner);
            if (inputLine == null) {
                isRunning = false;
                continue;
            }
            String input = inputLine.trim();
        // Checking the strings for equality, irrespective of case (eg,. uppercase, lowercase)
            if (input.equalsIgnoreCase("exit")) {
                isRunning = false;
                continue;
            }

            // Fast key-based lookup
            Account account = accounts.get(input);
            if (account == null) {
                System.out.println("Invalid PIN. Please try again.");
                continue;
            }

            displayMenu();
            System.out.print("Input an option (1-4): ");
            String choiceLine = nextLineOrNull(scanner);
            if (choiceLine == null) {
                isRunning = false;
                continue;
            }
            String choice = choiceLine.trim();

            switch (choice) {
                case "1":
                    System.out.printf("Current balance: $%.2f%n", account.getBalance());
                    break;

                case "2": {
                    System.out.print("Enter deposit amount: ");
                    String amountLine = nextLineOrNull(scanner);
                    if (amountLine == null) {
                        isRunning = false;
                        break;
                    }
                    try {  // Parse to BigDecimal for exact monetary arithmetic (rejects NaN/Infinity).
                        BigDecimal depositAmount = new BigDecimal(amountLine.trim());
                        boolean ok = account.deposit(depositAmount);
                        if (ok)
                            System.out.println("Deposit successful!");
                         else
                            System.out.println("Invalid amount. Deposit must be a positive number.");

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please input a valid number.");
                    }
                    break;
                }

                case "3": {
                    System.out.println("How much would you like to withdraw?");
                    System.out.println("1. $100");
                    System.out.println("2. $200");
                    System.out.println("3. $500");
                    System.out.println("4. Custom amount");
                    System.out.print("Input an option (1-4): ");
                    String withdrawChoiceLine = nextLineOrNull(scanner);
                    if (withdrawChoiceLine == null) {
                        isRunning = false;
                        break;
                    }
                    String withdrawChoice = withdrawChoiceLine.trim();

                    BigDecimal withdrawlAmount = null;
                    switch (withdrawChoice) {
                        case "1":
                            withdrawlAmount = new BigDecimal("100");
                            break;
                        case "2":
                            withdrawlAmount = new BigDecimal("200");
                            break;
                        case "3":
                            withdrawlAmount = new BigDecimal("500");
                            break;
                        case "4": {
                            System.out.print("Enter custom amount: ");
                            String amountLine = nextLineOrNull(scanner);
                            if (amountLine == null) {
                                isRunning = false;
                                break;
                            }
                            try {
                                withdrawlAmount = new BigDecimal(amountLine.trim());
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid amount. Please input a valid number.");
                            }
                            break;
                        }
                        default:
                            System.out.println("Invalid option. Please try again.");
                    }

                    if (withdrawlAmount != null) {
                        if (account.withdraw(withdrawlAmount))
                            System.out.println("Withdrawal successful!");
                         else
                            System.out.println("Insufficient funds /or invalid amount");
                    }
                    break;
                }

                case "4":
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        System.out.println("\n Thank you for using Simple Java ATM Program. Exiting.");
        scanner.close();
    }

    // Returns the next line, or null if the input stream has reached EOF (prevents NoSuchElementException).
    private static String nextLineOrNull(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private static void displayMenu() {
        System.out.println("\n=== ATM Menu ===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }
}


/*
PINs are stored as String to preserve leading zeros (e.g., "0123").
BigDecimal is used for precise monetary values and to avoid binary floating-point rounding errors
nextLineOrNull() prevents NoSuchElementException on EOF
BigDecimal(String) parsing rejects NaN/Infinity and catches NumberFormatException for non-numeric input
 */