public class BankAccount {

    private double balance;
    private static final double MAX_WITHDRAWAL = 1000.0;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws IllegalArgumentException, IllegalStateException {
        // Prüfung 1: Negativer Betrag
        if (amount < 0) {
            throw new IllegalArgumentException("Betrag ungültig: negativer Betrag");
        }

        // Prüfung 2: Betrag überschreitet Maximum
        if (amount > MAX_WITHDRAWAL) {
            throw new IllegalArgumentException("Betrag ungültig: Betrag überschreitet Maximum");
        }

        // Prüfung 3: Unzureichendes Guthaben
        if (balance < amount) {
            throw new IllegalStateException("Unzureichendes Guthaben");
        }

        // Abhebung durchführen
        balance -= amount;
    }




}