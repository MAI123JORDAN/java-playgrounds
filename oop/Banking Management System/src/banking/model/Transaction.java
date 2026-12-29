package banking.model;

import banking.enums.TransactionType;
import banking.exception.InvalidAmountException;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class Transaction {

    // Attributes
    private final int transactionId;
    private final int accountId;

    private final TransactionType type;

    private final BigDecimal amount;

    private final LocalDateTime createdAt;

    private final String description;

    private static int nextId = 1;


    // Constructor
    public Transaction(
            int accountId,
            TransactionType type,
            BigDecimal amount,
            String description) {

        // Validate account ID
        if (accountId <= 0) {
            throw new IllegalArgumentException(
                    "Account ID must be positive."
            );
        }

        // Validate transaction type
        if (type == null) {
            throw new IllegalArgumentException(
                    "Transaction type cannot be null."
            );
        }

        // Validate amount
        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Transaction amount must be greater than zero."
            );
        }

        // Validate description
        if (description == null ||
                description.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Transaction description cannot be empty."
            );
        }

        this.transactionId = nextId++;

        this.accountId = accountId;

        this.type = type;

        this.amount = amount;

        this.createdAt = LocalDateTime.now();

        this.description = description.trim();
    }


    // Getters
    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountId() {
        return accountId;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getDescription() {
        return description;
    }


    // toString()
    @Override
    public String toString() {

        return "Transaction ID: " + transactionId +
                "\nAccount ID: " + accountId +
                "\nType: " + type +
                "\nAmount: " + amount +
                "\nDate: " + createdAt +
                "\nDescription: " + description;
    }

}