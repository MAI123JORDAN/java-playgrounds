package banking.app;

import banking.exception.CustomerNotFoundException;
import banking.exception.AccountNotFoundException;

import banking.model.Account;
import banking.model.Customer;
import banking.model.CheckingAccount;

import banking.service.Bank;


import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank();

        // 1. Register Customers
        Customer customer1 = bank.registerCustomer("Mai Jordan", "maijordan111@gmail.com");
        Customer customer2 = bank.registerCustomer("Bong Shalom", "bongshalom237@gmail.com");
        Customer customer3 = bank.registerCustomer("Gracia Ollo", "graciaollo237@gmail.com");
        Customer customer4 = bank.registerCustomer("Mekue Raina", "mekueraina237@gmail.com");

        // 2. Open Savings Accounts for mai and shalom
        Account savings1 = bank.openSavingsAccount(
                customer1.getCustomerId(),
                new BigDecimal("100000"),
                new BigDecimal("0.06")
        );
        Account savings2 = bank.openSavingsAccount(
                customer1.getCustomerId(),
                new BigDecimal("200000"),
                new BigDecimal("0.08")
        );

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

        // 2.1 Opening checking account for gracia and raina
        Account checking1 = bank.openCheckingAccount(
                customer3.getCustomerId(),
                new BigDecimal("50000"),
                new BigDecimal("20000")
        );

        Account checking2 = bank.openCheckingAccount(
                customer3.getCustomerId(),
                new BigDecimal("40000"),
                new BigDecimal("30000")
        );

        Account checking3 = bank.openCheckingAccount(
                customer4.getCustomerId(),
                new BigDecimal("450000"),
                new BigDecimal("50000")
        );

        Account checking4 = bank.openCheckingAccount(
                customer4.getCustomerId(),
                new BigDecimal("590000"),
                new BigDecimal("21000")
        );

        // for mai
        Account checking5 = bank.openCheckingAccount(
                customer1.getCustomerId(),
                new BigDecimal("7850000"),
                new BigDecimal("400000")
        );

        // 3. Display Account Summaries
        displayAccountInfo(customer1, savings1);
        displayAccountInfo(customer1, savings2);
        displayAccountInfo(customer2, savings3);
        displayAccountInfo(customer3, checking1);
        displayAccountInfo(customer4, checking3);


        // 4. Test Invalid Customer Exception
        try {
            bank.openSavingsAccount(
                    999,
                    new BigDecimal("50000"),
                    new BigDecimal("0.06")
            );
        } catch (CustomerNotFoundException e) {
            System.out.println("\n===== EXCEPTION TEST =====");
            System.out.println("Account opening failed!");
            System.out.println(e.getMessage());
        }


        // 5. Test Deposit Transaction

        // 5.1 Deposit into a Savings Account
        System.out.println("\n===== SAVINGS ACCOUNT DEPOSIT TEST =====");

        BigDecimal savingsDeposit = new BigDecimal("15000");

        System.out.println("Account ID: " + savings1.getAccountId());
        System.out.println("Balance Before Deposit: " + savings1.getBalance());
        System.out.println("Deposit Amount: " + savingsDeposit);

        bank.deposit(savings1.getAccountId(), savingsDeposit);

        System.out.println("Balance After Deposit: " + savings1.getBalance());
        System.out.println("Deposit Successful!");


        // 5.2 Deposit into a Checking Account
        System.out.println("\n===== CHECKING ACCOUNT DEPOSIT TEST =====");

        BigDecimal checkingDeposit = new BigDecimal("25000");

        System.out.println("Account ID: " + checking1.getAccountId());
        System.out.println("Balance Before Deposit: " + checking1.getBalance());
        System.out.println("Deposit Amount: " + checkingDeposit);

        bank.deposit(checking1.getAccountId(), checkingDeposit);

        System.out.println("Balance After Deposit: " + checking1.getBalance());
        System.out.println("Deposit Successful!");


        // 6. Test Invalid Account Exception
        try {
            bank.deposit(
                    999,
                    new BigDecimal("10000")
            );
        } catch (AccountNotFoundException e) {
            System.out.println("\n===== INVALID ACCOUNT DEPOSIT TEST =====");
            System.out.println("Deposit failed!");
            System.out.println(e.getMessage());
        }

    }


    private static void displayAccountInfo(Customer customer, Account account) {
        System.out.println("\n===== " + account.getAccountType() + " ACCOUNT OPENED =====");
        System.out.println("Customer Name: " + customer.getFullName());
        System.out.println("Customer ID: " + account.getCustomerId());
        System.out.println("Account ID: " + account.getAccountId());
        System.out.println("Account Type: " + account.getAccountType());
        System.out.println("Opening Balance: " + account.getBalance());
        System.out.println("Account Status: " + account.getStatus());
        System.out.println("Customer Account IDs: " + customer.getAccountIds());

        if (account instanceof CheckingAccount checking) {
            System.out.println("Overdraft Limit: " + checking.getOverdraftLimit());
        } else {
            System.out.println("Monthly Interest: " + account.calculateMonthlyInterest());
        }
    }

}