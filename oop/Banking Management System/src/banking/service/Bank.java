package banking.service;

import banking.exception.CustomerNotFoundException;

import banking.model.Customer;
import banking.model.Account;
import banking.model.Transaction;
import banking.model.SavingsAccount;
import banking.model.CheckingAccount;

import java.util.Map;
import java.util.HashMap;

import java.util.List;
import java.util.ArrayList;

import java.math.BigDecimal;


public class Bank {

    // Collection of customers
    private final Map<Integer, Customer> customers;

    // Collection of accounts
    private final Map<Integer, Account> accounts;

    // Collection of transactions
    private final List<Transaction> transactions;

    // Register a new customer
    public Customer registerCustomer(String name, String email) {

        // Create customer object
        Customer customer = new Customer(name, email);

        // Store customer using their ID as the key
        customers.put(customer.getCustomerId(), customer);

        // Return registered customer
        return customer;
    }

    // Open a new savings account
    public Account openSavingsAccount (
            int customerId,
            BigDecimal opening,
            BigDecimal rate
    ) {
        // 1. Find the customer
        Customer customer = customers.get(customerId);

        // 2. Verify the customer exists
        if (customer == null) {

            throw new CustomerNotFoundException(
                    "Customer with ID " + customerId + " does not exist."
            );
        }

        // 3. Create new SavingsAccount
        Account account = new SavingsAccount(
                customerId,
                opening,
                rate
        );

        // 4. Store the account in the accounts collection
        accounts.put(account.getAccountId(), account);

        // 5. Update the customer account ID list
        customer.addAccountId(account.getAccountId());

        // 6. Return the newly created account
        return account;
    }

    // Open a new checking Account
    public Account openCheckingAccount(
            int customerId,
            BigDecimal opening,
            BigDecimal overdraft
    ){
        // 1. Find the customer
        Customer customer = customers.get(customerId);

        // 2. Verify that the customer exists
        if (customer == null) {

            throw new CustomerNotFoundException(
                    "Customer with ID : " + customerId + " does not exist."
            );
        }

        // 3. Create a new CheckingAccount
        Account account = new CheckingAccount(
                customerId,
                opening,
                overdraft
        );

        // 4. Store the account
        accounts.put(account.getAccountId(), account);

        // 5. Update customer's account ID list
        customer.addAccountId(account.getAccountId());

        // 6. Return the account
        return account;
    }


    // Constructor
    public Bank() {

        customers = new HashMap<>();

        accounts = new HashMap<>();

        transactions = new ArrayList<>();
    }

}