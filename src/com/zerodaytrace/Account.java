package com.zerodaytrace;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;


// Account class using Java Collectors Framework ArrayList for transaction history
public class Account {
    // Money is stored to 2 decimal places to avoid binary floating-point rounding errors.
    private static final int MONEY_SCALE = 2;
    private static final RoundingMode MONEY_ROUNDING = RoundingMode.HALF_EVEN;

    private final String pin;
    private BigDecimal balance;
    private final List<String> transactionHistory;  // Dynamic list for logs

    public Account(String pin, BigDecimal initialBalance) {
        this.pin = pin;
        this.balance = normalize(initialBalance);
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add("Account created with a balance: $" + this.balance);
    }

    // Rounds a monetary value to the standard scale so all balances share a consistent representation.
    private static BigDecimal normalize(BigDecimal amount) {
        return amount.setScale(MONEY_SCALE, MONEY_ROUNDING);
    }

// Deposit amount
    public boolean deposit(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            return false;
        }
        BigDecimal normalized = normalize(amount);
        balance = balance.add(normalized);
        transactionHistory.add("Deposited: $" + normalized);
        return true;
    }


    // Withdraw amount
    public boolean withdraw(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            return false;
        }
        BigDecimal normalized = normalize(amount);
        if (normalized.compareTo(balance) > 0) {
            return false;
        }
        balance = balance.subtract(normalized);
        transactionHistory.add("Withdrawn: $" + normalized);
        return true;
    }


    // Getters
    public String getPin() {
        return pin;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}
