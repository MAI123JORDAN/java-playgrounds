package banking.app;

import banking.model.Customer;
import banking.service.Bank;


public class Main {

    public static void main(String[] args) {

        // Create Bank
        Bank bank = new Bank();


        // Register first customer
        Customer customer1 = bank.registerCustomer(
                "John Smith",
                "john@gmail.com"
        );


        // Register second customer
        Customer customer2 = bank.registerCustomer(
                "Mary Jane",
                "mary@gmail.com"
        );


        // Register third customer
        Customer customer3 = bank.registerCustomer(
                "Peter Johnson",
                "peter@gmail.com"
        );


        // Display customer information
        System.out.println("===== REGISTERED CUSTOMERS =====\n");

        System.out.println(
                "Customer ID: " + customer1.getCustomerId()
        );

        System.out.println(
                "Name: " + customer1.getFullName()
        );

        System.out.println(
                "Email: " + customer1.getEmail()
        );

        System.out.println("\n-------------------------\n");


        System.out.println(
                "Customer ID: " + customer2.getCustomerId()
        );

        System.out.println(
                "Name: " + customer2.getFullName()
        );

        System.out.println(
                "Email: " + customer2.getEmail()
        );

        System.out.println("\n-------------------------\n");


        System.out.println(
                "Customer ID: " + customer3.getCustomerId()
        );

        System.out.println(
                "Name: " + customer3.getFullName()
        );

        System.out.println(
                "Email: " + customer3.getEmail()
        );

    }
}