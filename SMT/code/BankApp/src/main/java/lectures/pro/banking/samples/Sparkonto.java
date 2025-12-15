package lectures.pro.banking.samples;

import lectures.pro.banking.interfaces.Konto;

public class Sparkonto extends Konto {


  /*public void withdraw(double amount){
        if(amount <= balance){
            balance = balance - amount;
        }
        else{
            System.out.println("Auszahlung ist nicht möglich");
        }
  }*/

    public void withdraw(double amount){

        if(amount <= this.getBalance()){
            double balance = this.getBalance() - amount;
            setBalance(balance);
        }
        else{
            System.out.println("Auszahlung ist nicht möglich");
        }
    }

    @Override
    public void verzinsen(float zinssatz) {

    }
}
