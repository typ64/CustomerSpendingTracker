/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.myfirst.customerspendingtracker;

import java.math.BigDecimal;
import java.util.HashMap;   // Import HashMap to store customer data
import java.util.Scanner;   // Import Scanner for user input

// Define a class to represent each customer
class Customer {
    private String name;       // Customer's name
    private BigDecimal totalSpent; // Total amount spent by the customer

    // Constructor to initialize a customer with their name
    public Customer(String name) {
        this.name = name;
        this.totalSpent = new BigDecimal(0.00); // Initially, spending is zero
    }

    // Method to add a purchase amount to the total
    public void addPurchase(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            totalSpent = totalSpent.add(amount);
        }
    }

    // Getter for total spending
    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    // Getter for name
    public String getName() {
        return name;
    }
}

// Main class for the spending tracker
public class CustomerSpendingTracker {
    // A map to hold customers by their name
    private static HashMap<String, Customer> customers = new HashMap<>();

    // Scanner object to read input from the user
    private static Scanner scanner = new Scanner(System.in);

    // Entry point of the program
    public static void main(String[] args) {
        int choice;

        // Loop until the user chooses to exit
        do {
            // Display the main menu
            System.out.println("\n--- Customer Spending Tracker ---");
            System.out.println("1. Add New Customer");
            System.out.println("2. Record Purchase");
            System.out.println("3. View Customer Spending");
            System.out.println("4. List All Customers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = getIntegerInput(); // Read user's menu choice

            // Handle menu choices
            switch (choice) {
                case 1:
                    addNewCustomer(); // Add a customer
                    break;
                case 2:
                    recordPurchase(); // Add a purchase
                    break;
                case 3:
                    viewCustomerSpending(); // Show spending
                    break;
                case 4:
                    listAllCustomers(); // List customers
                    break;
                case 0:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0); // Repeat until user exits
    }

    // Adds a new customer to the map
    private static void addNewCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine().trim(); // Read and trim input

        if (!customers.containsKey(name)) {
            customers.put(name, new Customer(name)); // Add customer
            System.out.println("Customer added successfully.");
        } else {
            System.out.println("Customer already exists.");
        }
    }

    // Records a purchase for a customer
    private static void recordPurchase() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine().trim();

        if (customers.containsKey(name)) {
            System.out.print("Enter purchase amount: ");
            BigDecimal amount = getBigDecimalInput(); // Get the purchase amount

            if (amount.compareTo(BigDecimal.ZERO) >= 0) {
                customers.get(name).addPurchase(amount); // Add amount
                System.out.println("Purchase recorded.");
            } else {
                System.out.println("Amount must be positive.");
            }
        } else {
            System.out.println("Customer not found.");
        }
    }

    // Displays the total spending of a customer
    private static void viewCustomerSpending() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine().trim();

        if (customers.containsKey(name)) {
            BigDecimal total = customers.get(name).getTotalSpent(); // Get total spent
            System.out.printf("Total spending by %s: $%.2f\n", name, total);
        } else {
            System.out.println("Customer not found.");
        }
    }

    // Lists all customers and their total spending
    private static void listAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers available.");
        } else {
            System.out.println("\nCustomer List:");
            for (Customer customer : customers.values()) {
                System.out.printf("- %s: $%.2f\n", customer.getName(), customer.getTotalSpent());
            }
        }
    }

    // Helper method to safely read an integer input
    private static int getIntegerInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next(); // discard invalid input
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    // Helper method to safely read a BigDecimal input
    private static BigDecimal getBigDecimalInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next(); // discard invalid input
        }
        BigDecimal value = scanner.nextBigDecimal();
        scanner.nextLine(); // consume newline
        return value;
    }
}
