package banking.model;

import banking.enums.AccountType;

import java.math.BigDecimal;
import java.math.RoundingMode;


public final class CheckingAccount extends Account {

    // Attribute
    private final BigDecimal overdraftLimit;


    // Constructor
    public CheckingAccount(
            int customerId,
            BigDecimal openingBalance,
            BigDecimal overdraftLimit) {

        // Initialize parent class
        super(customerId, openingBalance);

        // Validate overdraft limit
        if (overdraftLimit == null ||
                overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Overdraft limit cannot be null or negative."
            );
        }

        this.overdraftLimit = overdraftLimit;
    }

    // Getter for overdraft limit
    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }



    // Minimum allowed balance
    @Override
    protected BigDecimal minimumAllowedBalance() {

        return overdraftLimit.negate();
    }


    // Calculate monthly interest
    @Override
    public BigDecimal calculateMonthlyInterest() {

        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }


    // Return account type
    @Override
    public AccountType getAccountType() {

        return AccountType.CHECKING;
    }

}