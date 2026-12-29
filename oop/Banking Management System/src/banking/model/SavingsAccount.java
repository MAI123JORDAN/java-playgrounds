package banking.model;

import banking.enums.AccountType;

import java.math.BigDecimal;
import java.math.RoundingMode;


public final class SavingsAccount extends Account {

    // Attribute
    private final BigDecimal annualInterestRate;


    // Constructor
    public SavingsAccount(
            int customerId,
            BigDecimal openingBalance,
            BigDecimal annualInterestRate) {

        // Initialize parent class
        super(customerId, openingBalance);

        // Validate interest rate
        if (annualInterestRate == null ||
                annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Interest rate cannot be null or negative."
            );
        }

        this.annualInterestRate = annualInterestRate;
    }


    // Minimum allowed balance
    @Override
    protected BigDecimal minimumAllowedBalance() {

        return BigDecimal.ZERO;
    }


    // Calculate monthly interest
    @Override
    public BigDecimal calculateMonthlyInterest() {

        return getBalance()
                .multiply(annualInterestRate)
                .divide(
                        BigDecimal.valueOf(12),
                        2,
                        RoundingMode.HALF_UP
                );
    }


    // Return account type
    @Override
    public AccountType getAccountType() {

        return AccountType.SAVINGS;
    }

}