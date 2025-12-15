package lectures.pro.banking.accounts;

import lectures.pro.banking.customer.Customer;

public abstract class AbstractAccount {
    private int accountId;
    private Customer accountOwner;
    private double balance;

    public AbstractAccount(Customer accountOwner, double balance) {
        this.accountOwner = accountOwner;
        this.balance = balance;
    }

    protected AbstractAccount() {
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public Customer getAccountOwner() {
        return accountOwner;
    }

    public void setAccountOwner(Customer accountOwner) {
        this.accountOwner = accountOwner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }
    public void withdraw(double amount) {
        System.out.println("ich bin in superklasse");
        balance = balance - amount;
    }


    public abstract void earnInterest();
}
