package banking.model;

import banking.enums.AccountStatus;
import banking.enums.AccountType;

import banking.exception.BankingException;
import banking.exception.InvalidAmountException;
import banking.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.time.LocalDate;


public abstract class Account {

    // Attributes
    private final int accountId;
    private final int customerId;

    private BigDecimal balance;

    private final LocalDate openedOn;

    private AccountStatus status;

    private static int nextId = 1;


    // Constructor
    protected Account(int customerId, BigDecimal openingBalance) {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be positive."
            );
        }

        if (openingBalance == null ||
                openingBalance.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Opening balance cannot be null or negative."
            );
        }

        this.accountId = nextId++;
        this.customerId = customerId;
        this.balance = openingBalance;
        this.openedOn = LocalDate.now();
        this.status = AccountStatus.ACTIVE;
    }


    // Getters
    public final int getAccountId() {
        return accountId;
    }

    public final int getCustomerId() {
        return customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }


    // Deposit operation
    public void deposit(BigDecimal amount) {

        checkActiveAccount();

        validateAmount(amount);

        balance = balance.add(amount);
    }


    // Withdrawal operation
    public void withdraw(BigDecimal amount) {

        checkActiveAccount();

        validateAmount(amount);

        BigDecimal newBalance = balance.subtract(amount);

        if (newBalance.compareTo(minimumAllowedBalance()) < 0) {

            throw new InsufficientFundsException(
                    "Insufficient funds for this withdrawal."
            );
        }

        balance = newBalance;
    }


    // Close account
    public void close() {

        if (status == AccountStatus.CLOSED) {

            throw new BankingException(
                    "This account is already closed."
            );
        }

        if (balance.compareTo(BigDecimal.ZERO) != 0) {

            throw new BankingException(
                    "Account cannot be closed unless its balance is zero."
            );
        }

        status = AccountStatus.CLOSED;
    }


    // Validate transaction amount
    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Transaction amount must be greater than zero."
            );
        }
    }


    // Check account status
    private void checkActiveAccount() {

        if (status != AccountStatus.ACTIVE) {

            throw new BankingException(
                    "This account is not active."
            );
        }
    }


    // Abstract methods
    protected abstract BigDecimal minimumAllowedBalance();

    public abstract BigDecimal calculateMonthlyInterest();

    public abstract AccountType getAccountType();

}