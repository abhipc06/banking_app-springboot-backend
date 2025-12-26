package com.BankingApplication.dto;

public class DepositMoney {
    private double amount;

    public double getAmount() {
        return amount;
    }

    public DepositMoney(double amount) {
        this.amount = amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public DepositMoney() {
    }
}
