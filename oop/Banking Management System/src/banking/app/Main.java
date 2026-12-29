package banking.app;

import banking.model.Customer;
import banking.model.Account;
import banking.service.Bank;

import banking.exception.CustomerNotFoundException;

import java.math.BigDecimal;


public class Main {

    public static void main(String[] args) {

        // Create Bank
        Bank bank = new Bank();


        // Register a customer
        Customer customer = bank.registerCustomer(
                "MAI JORDAN",
                "maijordan111@gmail.com"
        );


        // Open savings account
        Account savings = bank.openSavingsAccount(
                customer.getCustomerId(),
                new BigDecimal("100000"),
                new BigDecimal("0.06")
        );

        Account savings2 = bank.openSavingsAccount(
                customer.getCustomerId(),
                new BigDecimal("200000"),
                new BigDecimal("0.08")
        );


        // Display account information
        System.out.println("===== SAVINGS ACCOUNT OPENED =====\n");

        System.out.println(
                "Customer ID: " + savings.getCustomerId()
        );

        System.out.println(
                "Account ID: " + savings.getAccountId()
        );

        System.out.println(
                "Account Type: " + savings.getAccountType()
        );

        System.out.println(
                "Opening Balance: " + savings.getBalance()
        );

        System.out.println(
                "Account Status: " + savings.getStatus()
        );


        // Display customer account IDs
        System.out.println(
                "\nCustomer Account IDs: " +
                        customer.getAccountIds()
        );


        // Display monthly interest
        System.out.println(
                "Monthly Interest: " +
                        savings.calculateMonthlyInterest()
        );



        // Register another customer
        Customer customer2 = bank.registerCustomer(
                "Bong Shalom",
                "bongshalom237@gmail.com"
        );
        // Open savings account
        Account savings3 = bank.openSavingsAccount(
                customer2.getCustomerId(),
                new BigDecimal("500000"),
                new BigDecimal("0.02")
        );

        Account savings4 = bank.openSavingsAccount(
                customer2.getCustomerId(),
                new BigDecimal("20000"),
                new BigDecimal("0.08")
        );


        // Display account information
        System.out.println("===== SAVINGS ACCOUNT OPENED =====\n");

        System.out.println(
                "Customer ID: " + savings3.getCustomerId()
        );

        System.out.println(
                "Account ID: " + savings3.getAccountId()
        );

        System.out.println(
                "Account Type: " + savings3.getAccountType()
        );

        System.out.println(
                "Opening Balance: " + savings3.getBalance()
        );

        System.out.println(
                "Account Status: " + savings3.getStatus()
        );


        // Display customer account IDs
        System.out.println(
                "\nCustomer Account IDs: " +
                        customer2.getAccountIds()
        );


        // Display monthly interest
        System.out.println(
                "Monthly Interest: " +
                        savings3.calculateMonthlyInterest()
        );

    }
}