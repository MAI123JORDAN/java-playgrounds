package banking.service;

import banking.model.Customer;
import banking.model.Account;
import banking.model.Transaction;

import java.util.Map;
import java.util.HashMap;

import java.util.List;
import java.util.ArrayList;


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


    // Constructor
    public Bank() {

        customers = new HashMap<>();

        accounts = new HashMap<>();

        transactions = new ArrayList<>();
    }

}