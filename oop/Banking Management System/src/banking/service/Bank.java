package banking.service;

import banking.enums.TransactionType;

import banking.exception.AccountNotFoundException;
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
        Customer customer = getCustomerOrThrow(customerId);

        // 2. Create new SavingsAccount
        Account account = new SavingsAccount(
                customerId,
                opening,
                rate
        );

        // 3. Store the account and update customer's account ID list
        return saveAccount(customer, account);
    }

    // Open a new checking Account
    public Account openCheckingAccount(
            int customerId,
            BigDecimal opening,
            BigDecimal overdraft
    ){
        // 1. Find the customer
        Customer customer = getCustomerOrThrow(customerId);

        // 2. Create a new CheckingAccount
        Account account = new CheckingAccount(
                customerId,
                opening,
                overdraft
        );

        // 3. Store the account and update customer's account ID list
        return saveAccount(customer, account);
    }


    // Deposit money into an account
    public void deposit(int accountId, BigDecimal amount) {

        // 1. Find the account
        Account account = getAccountOrThrow(accountId);

        // 2. Perform the deposit
        account.deposit(amount);

        // 3. Create a transaction record
        Transaction transaction = new Transaction(
                accountId,
                TransactionType.DEPOSIT,
                amount,
                "Cash deposit"
        );

        // 4. Store the transaction
        transactions.add(transaction);

    }


    // Find a customer or throw an exception if they don't exist
    private Customer getCustomerOrThrow(int customerId) {

        Customer customer = customers.get(customerId);

        if (customer == null) {

            throw new CustomerNotFoundException(
                    "Customer with ID " + customerId + " does not exist."
            );
        }

        return customer;
    }


    // Find an account or throw an exception if it doesn't exist
    private Account getAccountOrThrow(int accountId) {

        Account account = accounts.get(accountId);

        if (account == null) {

            throw new AccountNotFoundException(
                    "Account with ID " + accountId + " does not exist."
            );
        }

        return account;
    }


    // Store an account and update the customer's account ID list
    private Account saveAccount(Customer customer, Account account) {

        // Store the account
        accounts.put(account.getAccountId(), account);

        // Update customer's account ID list
        customer.addAccountId(account.getAccountId());

        return account;
    }


    // Constructor
    public Bank() {

        customers = new HashMap<>();

        accounts = new HashMap<>();

        transactions = new ArrayList<>();
    }

}