package com.BankingApplication.dto;

public class WithdrawMoney {
    private double amount;

    public double getAmount() {
        return amount;
    }

    public WithdrawMoney(double amount) {
        this.amount = amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public WithdrawMoney() {
    }
}
