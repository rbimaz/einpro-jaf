package lectures.pro.banking.accounts;


import lectures.pro.banking.customer.Customer;

public class Main {
    public static void main(String[] args) {

       /* GiroKonto myGiro = new GiroKonto();
        myGiro.setAccountOwner("Max Mustermann");
        System.out.println("Inhaber ist ="+ myGiro.getAccountOwner());*/

        Account myAccount1 = new Account();
        myAccount1.deposit(500);
        myAccount1.earnInterest();
        System.out.println("current balance is now: "+ myAccount1.getBalance());
        System.out.println("kontonummer ="+ myAccount1.getAccountId());

        Account myAccount2 = new Account();

        System.out.println("kontonummer ="+ myAccount2.getAccountId());

        Account myAccount3 = new Account();
        System.out.println("kontonummer ="+ myAccount3.getAccountId());

        System.out.println("myAccount1 ="+ myAccount1.toString());
        if(myAccount3.equals(myAccount1)){
            System.out.println("Instanzen sind gleich");
        }
        else{
            System.out.println("ungleich!!");
        }
        Customer customer = new Customer();
        customer.setFirstName("hannes");
        customer.setLastName("Meyer");

        SavingsAccount mySavings1 = new SavingsAccount();
        int amount = 10;
        double damount = 12;
        mySavings1.withdraw(amount);
        mySavings1.withdraw(damount);






    }
}