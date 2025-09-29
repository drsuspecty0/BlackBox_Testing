package com.footballbetting.model;

public class User {
    private String username;
    private String password;
    private double balance;
    private BankAccount bankAccount;
    private boolean bankVerified;
    
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
        this.bankVerified = false;
    }
    
    // Getters and setters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public BankAccount getBankAccount() { return bankAccount; }
    public void setBankAccount(BankAccount bankAccount) { this.bankAccount = bankAccount; }
    public boolean isBankVerified() { return bankVerified; }
    public void setBankVerified(boolean bankVerified) { this.bankVerified = bankVerified; }
}