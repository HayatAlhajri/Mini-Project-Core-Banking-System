package miniProject;

import java.io.Serializable;

public abstract class Account implements Serializable {

    protected int accountNumber;

    protected double balance;

    protected Customer customer;

    public Account(int accountNumber, double balance, Customer customer) {

        this.accountNumber = accountNumber;

        this.balance = balance;

        this.customer = customer;
    }

    public void deposit(double amount) {

        if (amount <= 0) {

            throw new IllegalArgumentException("Invalid Deposit Amount");
        }

        balance += amount;
    }

    public abstract void withdraw(double amount);

    public void displayDetails() {

        System.out.println("\nAccount Number : " + accountNumber);

        System.out.println("Customer Name : " + customer.getCustomerName());

        System.out.println("Balance : " + balance);
    }

    public int getAccountNumber() {

        return accountNumber;
    }

    public double getBalance() {

        return balance;
    }

    public Customer getCustomer() {

        return customer;
    }

}