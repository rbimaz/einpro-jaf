package lectures.pro.banking.accounts;


import lectures.pro.banking.customer.Customer;

public class GiroKonto extends Account {
    private double dailyLimit;
    private static String bankName = "Deutsche Bank";

    //Zinssatz
    private double targetInterestRate = 0.08;

    public GiroKonto(Customer accountOwner, double balance, double interestRate, double targetInterestRate) {
       super(accountOwner, balance, interestRate);
       this.targetInterestRate = targetInterestRate;

    }
    public GiroKonto() {}


    public double getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(double dailyLimit) {
        this.dailyLimit = dailyLimit;
    }
    @Override
    public void earnInterest() {
        if(getBalance()>0){
            super.earnInterest();
        }
        else{
            double interest = this.getBalance() * targetInterestRate / 12;
            this.withdraw(interest);
        }

    }
    public String getBankName(){
        return bankName;
    }
}
