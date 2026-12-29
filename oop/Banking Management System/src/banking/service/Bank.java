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


    // Constructor
    public Bank() {

        customers = new HashMap<>();

        accounts = new HashMap<>();

        transactions = new ArrayList<>();
    }

}