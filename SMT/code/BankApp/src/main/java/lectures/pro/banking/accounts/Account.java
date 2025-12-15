package lectures.pro.banking.accounts;

import lectures.pro.banking.customer.Customer;


public class Account extends AbstractAccount {



    private double interestRate = 0.04;

    public Account(Customer accountOwner, double balance, double interestRate) {
        super(accountOwner, balance);
        this.interestRate = interestRate;
    }
    public Account(){

    }

    @Override
    public void earnInterest() {
        double interest = this.getBalance() * interestRate / 12;
        this.deposit(interest);
    }








}
