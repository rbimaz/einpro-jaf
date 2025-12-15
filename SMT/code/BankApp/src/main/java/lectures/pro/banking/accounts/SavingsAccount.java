package lectures.pro.banking.accounts;


public class SavingsAccount extends Account {


    public void withdraw(int amount){
        System.out.println("ich bin in subklasse");
        if(amount >this.getBalance() ){
            System.out.println("Guthaben reicht nicht für die Abhehubg aus!!");
        }

    }
}
