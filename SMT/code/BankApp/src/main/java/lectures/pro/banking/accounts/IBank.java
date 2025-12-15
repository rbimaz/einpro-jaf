package lectures.pro.banking.accounts;

import lectures.pro.banking.customer.Customer;

public interface IBank {
    public void addAccount(Account account);

    /**
     * Mit dieser Methode wird eine Instanz von Customer in das Banksystem gespeichert.
     * @param customer Instanz von Customer, die hinzugefügt werden ssoll.
     *  Das System überürüft, ob der Kunde bereits aufgenommen wurde und gibt ggf. eine Fehlermeldung zurück.
     */
    public void addCustomer(Customer customer);
}
